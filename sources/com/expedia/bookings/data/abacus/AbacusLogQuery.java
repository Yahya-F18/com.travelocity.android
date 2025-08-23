package com.expedia.bookings.data.abacus;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class AbacusLogQuery extends AbacusBaseQuery {
    public List<AbacusTest> evaluatedExperiments;

    public AbacusLogQuery(String str, int i14, int i15) {
        super(str, i14, i15);
        this.evaluatedExperiments = new ArrayList();
    }

    public void addExperiment(AbacusTest abacusTest) {
        if (abacusTest != null) {
            this.evaluatedExperiments.add(abacusTest);
        }
    }
}
