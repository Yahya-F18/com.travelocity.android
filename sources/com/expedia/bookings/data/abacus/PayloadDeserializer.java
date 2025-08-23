package com.expedia.bookings.data.abacus;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.google.gson.AbstractC19433k;
import com.google.gson.C19427e;
import com.google.gson.C19430h;
import com.google.gson.C19435m;
import com.google.gson.InterfaceC19431i;
import com.google.gson.InterfaceC19432j;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class PayloadDeserializer implements InterfaceC19432j<AbacusResponse> {
    private static final List<Integer> abacusFailureCodes = Arrays.asList(50001, 50002, 50004, 50005);

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.InterfaceC19432j
    public AbacusResponse deserialize(AbstractC19433k abstractC19433k, Type type, InterfaceC19431i interfaceC19431i) throws JsonParseException {
        AbacusResponse abacusResponse = new AbacusResponse();
        C19430h c19430hM53966E = abstractC19433k.m53956k().m53966E("evaluatedExperiments");
        C19435m c19435mM53967F = abstractC19433k.m53956k().m53967F(GrowthMobileProviderImpl.MESSAGE);
        Boolean boolValueOf = Boolean.FALSE;
        if (c19435mM53967F != null) {
            boolValueOf = Boolean.valueOf(c19435mM53967F.m53965D("type").mo53949o().contains("ERROR") || abacusFailureCodes.contains(Integer.valueOf(Integer.parseInt(c19435mM53967F.m53965D("id").mo53949o()))));
        }
        HashMap map = new HashMap();
        Iterator<AbstractC19433k> it = c19430hM53966E.iterator();
        while (it.hasNext()) {
            AbacusTest abacusTest = (AbacusTest) new C19427e().m53901g(it.next().m53956k(), AbacusTest.class);
            map.put(Integer.valueOf(abacusTest.f48281id), abacusTest);
        }
        abacusResponse.setIsError(boolValueOf);
        abacusResponse.setAbacusTestMap(map);
        return abacusResponse;
    }
}
