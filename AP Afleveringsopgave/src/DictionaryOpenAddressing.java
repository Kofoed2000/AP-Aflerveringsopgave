
public class DictionaryOpenAddressing<K, V> implements Dictionary<K, V> {

    private static class Entry<K, V> {
        K key;
        V value;

        Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private Entry<K, V>[] table;
    private int size;
    private final Entry<K, V> DELETED = new Entry<>(null, null);

    @SuppressWarnings("unchecked")
    public DictionaryOpenAddressing(int capacity) {
        table = (Entry<K, V>[]) new Entry[capacity];
        size = 0;
    }

    public DictionaryOpenAddressing() {
        this(11);
    }

    private int hash(K key) {
        return Math.abs(key.hashCode()) % table.length;
    }

    @Override
    public V put(K key, V value) {
        if (key == null) {
            throw new IllegalArgumentException("Key må ikke være null");
        }

        int index = hash(key);
        int firstDeletedIndex = -1;

        for (int i = 0; i < table.length; i++) {
            int probeIndex = (index + i) % table.length;
            Entry<K, V> entry = table[probeIndex];

            if (entry == null) {
                if (firstDeletedIndex != -1) {
                    table[firstDeletedIndex] = new Entry<>(key, value);
                } else {
                    table[probeIndex] = new Entry<>(key, value);
                }
                size++;
                return null;
            }

            if (entry == DELETED) {
                if (firstDeletedIndex == -1) {
                    firstDeletedIndex = probeIndex;
                }
            } else if (entry.key.equals(key)) {
                V oldValue = entry.value;
                entry.value = value;
                return oldValue;
            }
        }

        if (firstDeletedIndex != -1) {
            table[firstDeletedIndex] = new Entry<>(key, value);
            size++;
            return null;
        }

        throw new IllegalStateException("Tabellen er fuld");
    }

    @Override
    public V get(K key) {
        if (key == null) {
            return null;
        }

        int index = hash(key);

        for (int i = 0; i < table.length; i++) {
            int probeIndex = (index + i) % table.length;
            Entry<K, V> entry = table[probeIndex];

            if (entry == null) {
                return null;
            }

            if (entry != DELETED && entry.key.equals(key)) {
                return entry.value;
            }
        }

        return null;
    }

    @Override
    public V remove(K key) {
        if (key == null) {
            return null;
        }

        int index = hash(key);

        for (int i = 0; i < table.length; i++) {
            int probeIndex = (index + i) % table.length;
            Entry<K, V> entry = table[probeIndex];

            if (entry == null) {
                return null;
            }

            if (entry != DELETED && entry.key.equals(key)) {
                V oldValue = entry.value;
                table[probeIndex] = DELETED;
                size--;
                return oldValue;
            }
        }

        return null;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }
}