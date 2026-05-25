package run;

import chain.*;
import decorator.*;
import entity.CacheEntry;
import observer.*;
import proxy.DatabaseProxy;
import strategy.*;
import util.DataReader;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    private static final Logger logger = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        logger.info("--- 1. Чтение параметров из файла через Stream API ---");
        DataReader reader = new DataReader();
        String filePath = "cache_input.txt";

        try {
            List<CacheEntry> importedEntries = reader.readCacheEntries(filePath);
            logger.info("Успешно загружено валидных записей из файла: {}", importedEntries.size());
            importedEntries.forEach(entry -> logger.info(" > Загружено: {}", entry));
        } catch (IOException e) {
            logger.warn("Замечание: Файл {} не найден. Используем ручной ввод данных для демонстрации.", filePath);
        }

        logger.info("--- 2. Проверка работы Цепочки Обязанностей (L1 -> L2 -> L3 -> DB) ---");

        DatabaseProxy dbProxy = new DatabaseProxy();

        L1CacheHandler l1Cache = new L1CacheHandler();
        L2CacheHandler l2Cache = new L2CacheHandler();
        L3CacheHandler l3Cache = new L3CacheHandler();
        DatabaseHandler dbHandler = new DatabaseHandler(dbProxy);

        l1Cache.setNextHandler(l2Cache);
        l2Cache.setNextHandler(l3Cache);
        l3Cache.setNextHandler(dbHandler);

        l1Cache.put("L1_Key", "Данные_из_быстрого_L1");
        l2Cache.put("L2_Key", "Данные_из_емкого_L2");
        l3Cache.put("L3_Key", "Данные_из_медленного_L3");

        logger.info("Запрос 'L1_Key': {}", l1Cache.handleRequest("L1_Key"));
        logger.info("Запрос 'L2_Key': {}", l1Cache.handleRequest("L2_Key"));
        logger.info("Запрос 'L3_Key': {}", l1Cache.handleRequest("L3_Key"));
        logger.info("Запрос 'ID1' (первый раз): {}", l1Cache.handleRequest("ID1"));
        logger.info("Количество тяжелых обращений к БД: {}", dbProxy.getHeavyQueryCount());
        logger.info("Запрос 'ID1' (второй раз): {}", l1Cache.handleRequest("ID1"));
        logger.info("Количество тяжелых обращений к БД (не изменилось): {}", dbProxy.getHeavyQueryCount());

        logger.info("Запрос 'UNKNOWN': {}", l1Cache.handleRequest("UNKNOWN"));

        logger.info("--- 3. Проверка стратегий вытеснения данных (Eviction) ---");

        Map<String, Integer> frequencies = new HashMap<>();
        Map<String, Long> timestamps = new HashMap<>();
        long now = System.currentTimeMillis();

        frequencies.put("Элемент_А", 10); timestamps.put("Элемент_А", now - 1000L);
        frequencies.put("Элемент_Б", 2);  timestamps.put("Элемент_Б", now - 8000L);
        frequencies.put("Элемент_В", 15); timestamps.put("Элемент_В", now - 3000L);

        EvictionStrategy lru = new LruEvictionStrategy();
        EvictionStrategy lfu = new LfuEvictionStrategy();
        EvictionStrategy ttl = new TtlStrategy(5000);

        logger.info("Стратегия LRU (Вытеснить старейший по времени): {}", lru.selectKeyToEvict(frequencies, timestamps));
        logger.info("Стратегия LFU (Вытеснить самый невостребованный): {}", lfu.selectKeyToEvict(frequencies, timestamps));
        logger.info("Стратегия TTL (Вытеснить просроченный, TTL=5s): {}", ttl.selectKeyToEvict(frequencies, timestamps));

        logger.info("--- 4. Проверка паттерна Наблюдатель (Инвалидация) ---");

        InvalidationNotifier notifier = new InvalidationNotifier();

        CacheNode node1 = new CacheNode("Узел-Европа");
        CacheNode node2 = new CacheNode("Узел-Азия");

        node1.putLocal("session_777", "User_Data_Active");
        node2.putLocal("session_777", "User_Data_Active");

        notifier.registerObserver(node1);
        notifier.registerObserver(node2);

        logger.info("Данные на Узле-Европа до сброса: {}", node1.getLocal("session_777"));

        logger.info(">> Рассылка события: Ключ 'session_777' устарел! <<");
        notifier.notifyInvalidation("session_777");

        logger.info("Данные на Узле-Европа после сброса: {}", node1.getLocal("session_777"));
        logger.info("Данные на Узле-Азия после сброса: {}", node2.getLocal("session_777"));

        logger.info("--- 5. Проверка паттерна Декоратор (Метрики + Логирование + Сжатие) ---");

        CacheComponent myCache = new BaseCache();
        MetricDecorator metricDecoratedCache = new MetricDecorator(myCache);
        CompressionDecorator compressedCache = new CompressionDecorator(metricDecoratedCache);
        LoggingDecorator fullyDecoratedCache = new LoggingDecorator(compressedCache);

        fullyDecoratedCache.put("secure_token", "AAA-BBB-CCC");
        logger.info("Лог системы: {}", fullyDecoratedCache.getLastLog());

        String retrieved = fullyDecoratedCache.get("secure_token");
        logger.info("Лог системы: {}", fullyDecoratedCache.getLastLog());
        logger.info("Полученное значение (после распаковки): {}", retrieved);

        logger.info("Всего зафиксировано операций сквозь декоратор: {}", fullyDecoratedCache.getMetricCount());
    }
}
