import components.map.Map;
import components.map.Map1L;
import components.sequence.Sequence;
import components.sequence.Sequence1L;

/**
 * Proof-of-possibility implementation for "Agent Memory Ledger" using OSU
 * components. Single Java file, no interface/abstract hierarchy.
 */
public class AgentMemoryLedger {

    private static final class Record {
        final String agentId;
        final String content;
        double weight;

        Record(String agentId, String content, double weight) {
            this.agentId = agentId;
            this.content = content;
            this.weight = weight;
        }

        @Override
        public String toString() {
            return "(" + this.agentId + ", \"" + this.content + "\", "
                    + this.weight + ")";
        }
    }

    private final Map<String, Sequence<Record>> ledger;

    public AgentMemoryLedger() {
        this.ledger = new Map1L<>();
    }

    public void addRecord(String agentId, String content, double weight) {
        if (!this.ledger.hasKey(agentId)) {
            this.ledger.add(agentId, new Sequence1L<Record>());
        }
        this.ledger.value(agentId).add(this.ledger.value(agentId).length(),
                new Record(agentId, content, weight));
    }

    public Record removeOldestRecord(String agentId) {
        if (!this.ledger.hasKey(agentId)) {
            return null;
        }
        Sequence<Record> seq = this.ledger.value(agentId);
        Record r = seq.remove(0);
        if (seq.length() == 0) {
            this.ledger.remove(agentId);
        }
        return r;
    }

    public int size(String agentId) {
        if (!this.ledger.hasKey(agentId)) {
            return 0;
        }
        return this.ledger.value(agentId).length();
    }

    public void clearAgent(String agentId) {
        if (this.ledger.hasKey(agentId)) {
            this.ledger.remove(agentId);
        }
    }

    public void clearAll() {
        this.ledger.clear();
    }

    public Record getMostRecent(String agentId) {
        if (!this.ledger.hasKey(agentId)) {
            return null;
        }
        Sequence<Record> seq = this.ledger.value(agentId);
        if (seq.length() == 0) {
            return null;
        }
        return seq.entry(seq.length() - 1);
    }

    public boolean containsContent(String agentId, String substring) {
        if (!this.ledger.hasKey(agentId)) {
            return false;
        }
        Sequence<Record> seq = this.ledger.value(agentId);
        for (int i = 0; i < seq.length(); i++) {
            if (seq.entry(i).content.contains(substring)) {
                return true;
            }
        }
        return false;
    }

    public String dumpAgent(String agentId) {
        if (!this.ledger.hasKey(agentId)) {
            return agentId + ": []";
        }
        return agentId + ": " + this.ledger.value(agentId).toString();
    }

    public static void main(String[] args) {
        AgentMemoryLedger ledger = new AgentMemoryLedger();

        ledger.addRecord("agentA", "Saw user ask about stacks", 0.7);
        ledger.addRecord("agentA", "Noted confusion about consistency", 0.9);
        ledger.addRecord("agentB", "Follow-up on kernel methods", 0.6);

        System.out.println(ledger.dumpAgent("agentA"));
        System.out.println(ledger.dumpAgent("agentB"));
        System.out.println("size(agentA) = " + ledger.size("agentA"));
        System.out.println(
                "mostRecent(agentA) = " + ledger.getMostRecent("agentA"));
        System.out.println("containsContent(agentA, \"consistency\") = "
                + ledger.containsContent("agentA", "consistency"));

        System.out.println("removeOldestRecord(agentA) = "
                + ledger.removeOldestRecord("agentA"));
        System.out.println(ledger.dumpAgent("agentA"));
    }
}
