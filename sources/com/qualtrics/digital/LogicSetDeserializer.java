package com.qualtrics.digital;

import com.google.gson.AbstractC19433k;
import com.google.gson.C19428f;
import com.google.gson.C19435m;
import com.google.gson.InterfaceC19431i;
import com.google.gson.InterfaceC19432j;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* compiled from: Deserializers.java */
/* loaded from: classes11.dex */
class LogicSetDeserializer extends BaseCollectionDeserializer implements InterfaceC19432j<LogicSet> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.InterfaceC19432j
    public LogicSet deserialize(AbstractC19433k abstractC19433k, Type type, InterfaceC19431i interfaceC19431i) throws JsonParseException {
        C19435m c19435mM53956k = abstractC19433k.m53956k();
        C19428f c19428f = new C19428f();
        c19428f.m53937e(Expression.class, new ExpressionDeserializer());
        ArrayList arrayList = new ArrayList();
        createCollection(c19435mM53956k, arrayList, c19428f, Expression.class);
        return new LogicSet(c19435mM53956k.m53965D("Type").mo53949o(), arrayList);
    }
}
