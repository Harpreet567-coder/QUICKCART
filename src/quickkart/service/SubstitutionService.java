package quickkart.service;

import quickkart.model.Substitution;

import java.util.*;

public class SubstitutionService {

    private Map<Integer, Substitution> substitutions =
            new HashMap<Integer, Substitution>();

    public void add(Substitution substitution) {
        substitutions.put(substitution.getOriginalProductId(), substitution);
    }

    public Substitution find(int originalProductId) {
        return substitutions.get(originalProductId);
    }

    public int count() {
        return substitutions.size();
    }
}