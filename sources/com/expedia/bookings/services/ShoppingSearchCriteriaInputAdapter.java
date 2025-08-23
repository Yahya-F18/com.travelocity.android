package com.expedia.bookings.services;

import com.google.gson.AbstractC19433k;
import com.google.gson.C19430h;
import com.google.gson.C19435m;
import com.google.gson.InterfaceC19431i;
import com.google.gson.InterfaceC19432j;
import com.google.gson.InterfaceC19438p;
import com.google.gson.InterfaceC19439q;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.BooleanValueInput;
import md0.DateInput;
import md0.DateValueInput;
import md0.NumberValueInput;
import md0.RangeValueInput;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingSearchCriteriaInputAdapter.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0011\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/services/ShoppingSearchCriteriaInputAdapter;", "Lcom/google/gson/q;", "Lmd0/ge3;", "Lcom/google/gson/j;", "<init>", "()V", "src", "Ljava/lang/reflect/Type;", "typeOfSrc", "Lcom/google/gson/p;", "context", "Lcom/google/gson/k;", "serialize", "(Lmd0/ge3;Ljava/lang/reflect/Type;Lcom/google/gson/p;)Lcom/google/gson/k;", TypeaheadConstants.RESPONSE_FORMAT, "typeOfT", "Lcom/google/gson/i;", "deserialize", "(Lcom/google/gson/k;Ljava/lang/reflect/Type;Lcom/google/gson/i;)Lmd0/ge3;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class ShoppingSearchCriteriaInputAdapter implements InterfaceC19439q<ShoppingSearchCriteriaInput>, InterfaceC19432j<ShoppingSearchCriteriaInput> {
    @Override // com.google.gson.InterfaceC19432j
    @NotNull
    public ShoppingSearchCriteriaInput deserialize(AbstractC19433k json, Type typeOfT, InterfaceC19431i context) {
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInput = new ShoppingSearchCriteriaInput(null, null, null, null, null, 31, null);
        if (json == null) {
            return shoppingSearchCriteriaInput;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        C19435m c19435m = (C19435m) json;
        if (c19435m.m53969H("selections")) {
            C19430h c19430hM53966E = c19435m.m53966E("selections");
            Intrinsics.m123812g(c19430hM53966E);
            for (AbstractC19433k abstractC19433k : c19430hM53966E) {
                Intrinsics.m123813h(abstractC19433k, "null cannot be cast to non-null type com.google.gson.JsonObject");
                C19435m c19435m2 = (C19435m) abstractC19433k;
                String strMo53949o = c19435m2.m53965D("id").mo53949o();
                Intrinsics.checkNotNullExpressionValue(strMo53949o, "getAsString(...)");
                String strMo53949o2 = c19435m2.m53965D("value").mo53949o();
                Intrinsics.checkNotNullExpressionValue(strMo53949o2, "getAsString(...)");
                arrayList.add(new SelectedValueInput(strMo53949o, strMo53949o2));
            }
        }
        if (c19435m.m53969H("counts")) {
            C19430h c19430hM53966E2 = c19435m.m53966E("counts");
            Intrinsics.m123812g(c19430hM53966E2);
            for (AbstractC19433k abstractC19433k2 : c19430hM53966E2) {
                Intrinsics.m123813h(abstractC19433k2, "null cannot be cast to non-null type com.google.gson.JsonObject");
                C19435m c19435m3 = (C19435m) abstractC19433k2;
                String strMo53949o3 = c19435m3.m53965D("id").mo53949o();
                Intrinsics.checkNotNullExpressionValue(strMo53949o3, "getAsString(...)");
                arrayList2.add(new NumberValueInput(strMo53949o3, c19435m3.m53965D("value").mo53946i()));
            }
        }
        if (c19435m.m53969H("booleans")) {
            C19430h c19430hM53966E3 = c19435m.m53966E("booleans");
            Intrinsics.m123812g(c19430hM53966E3);
            for (AbstractC19433k abstractC19433k3 : c19430hM53966E3) {
                Intrinsics.m123813h(abstractC19433k3, "null cannot be cast to non-null type com.google.gson.JsonObject");
                C19435m c19435m4 = (C19435m) abstractC19433k3;
                String strMo53949o4 = c19435m4.m53965D("id").mo53949o();
                Intrinsics.checkNotNullExpressionValue(strMo53949o4, "getAsString(...)");
                arrayList3.add(new BooleanValueInput(strMo53949o4, c19435m4.m53965D("value").mo53945b()));
            }
        }
        if (c19435m.m53969H("dates")) {
            C19430h c19430hM53966E4 = c19435m.m53966E("dates");
            Intrinsics.m123812g(c19430hM53966E4);
            Iterator<AbstractC19433k> it = c19430hM53966E4.iterator();
            while (it.hasNext()) {
                AbstractC19433k next = it.next();
                Intrinsics.m123813h(next, "null cannot be cast to non-null type com.google.gson.JsonObject");
                C19435m c19435m5 = (C19435m) next;
                String strMo53949o5 = c19435m5.m53965D("id").mo53949o();
                Intrinsics.checkNotNullExpressionValue(strMo53949o5, "getAsString(...)");
                arrayList4.add(new DateValueInput(strMo53949o5, new DateInput(c19435m5.m53965D("value").m53956k().m53965D("day").mo53946i(), c19435m5.m53965D("value").m53956k().m53965D("month").mo53946i(), c19435m5.m53965D("value").m53956k().m53965D("year").mo53946i())));
                shoppingSearchCriteriaInput = shoppingSearchCriteriaInput;
                it = it;
                arrayList = arrayList;
            }
        }
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInput2 = shoppingSearchCriteriaInput;
        ArrayList arrayList6 = arrayList;
        if (c19435m.m53969H("ranges")) {
            C19430h c19430hM53966E5 = c19435m.m53966E("ranges");
            Intrinsics.m123812g(c19430hM53966E5);
            for (AbstractC19433k abstractC19433k4 : c19430hM53966E5) {
                Intrinsics.m123813h(abstractC19433k4, "null cannot be cast to non-null type com.google.gson.JsonObject");
                C19435m c19435m6 = (C19435m) abstractC19433k4;
                String strMo53949o6 = c19435m6.m53965D("id").mo53949o();
                Intrinsics.checkNotNullExpressionValue(strMo53949o6, "getAsString(...)");
                arrayList5.add(new RangeValueInput(strMo53949o6, c19435m6.m53965D("max").mo53946i(), c19435m6.m53965D("min").mo53946i()));
            }
        }
        return shoppingSearchCriteriaInput2.m150477a(!arrayList3.isEmpty() ? AbstractC46506w0.INSTANCE.m146518b(arrayList3) : AbstractC46506w0.INSTANCE.m146517a(), !arrayList2.isEmpty() ? AbstractC46506w0.INSTANCE.m146518b(arrayList2) : AbstractC46506w0.INSTANCE.m146517a(), !arrayList4.isEmpty() ? AbstractC46506w0.INSTANCE.m146518b(arrayList4) : AbstractC46506w0.INSTANCE.m146517a(), !arrayList5.isEmpty() ? AbstractC46506w0.INSTANCE.m146518b(arrayList5) : AbstractC46506w0.INSTANCE.m146517a(), !arrayList6.isEmpty() ? AbstractC46506w0.INSTANCE.m146518b(arrayList6) : AbstractC46506w0.INSTANCE.m146517a());
    }

    @Override // com.google.gson.InterfaceC19439q
    @NotNull
    public AbstractC19433k serialize(@NotNull ShoppingSearchCriteriaInput src, Type typeOfSrc, InterfaceC19438p context) {
        Intrinsics.checkNotNullParameter(src, "src");
        C19435m c19435m = new C19435m();
        List<SelectedValueInput> listM146515a = src.m150482g().m146515a();
        if (listM146515a != null) {
            C19430h c19430h = new C19430h();
            for (SelectedValueInput selectedValueInput : listM146515a) {
                C19435m c19435m2 = new C19435m();
                c19435m2.m53962A("id", selectedValueInput.getId());
                c19435m2.m53962A("value", selectedValueInput.getValue());
                c19430h.m53950u(c19435m2);
            }
            c19435m.m53972u("selections", c19430h);
        }
        List<NumberValueInput> listM146515a2 = src.m150479d().m146515a();
        if (listM146515a2 != null) {
            C19430h c19430h2 = new C19430h();
            for (NumberValueInput numberValueInput : listM146515a2) {
                C19435m c19435m3 = new C19435m();
                c19435m3.m53962A("id", numberValueInput.getId());
                c19435m3.m53975y("value", Integer.valueOf(numberValueInput.getValue()));
                c19430h2.m53950u(c19435m3);
            }
            c19435m.m53972u("counts", c19430h2);
        }
        List<BooleanValueInput> listM146515a3 = src.m150478c().m146515a();
        if (listM146515a3 != null) {
            C19430h c19430h3 = new C19430h();
            for (BooleanValueInput booleanValueInput : listM146515a3) {
                C19435m c19435m4 = new C19435m();
                c19435m4.m53962A("id", booleanValueInput.getId());
                c19435m4.m53973v("value", Boolean.valueOf(booleanValueInput.getValue()));
                c19430h3.m53950u(c19435m4);
            }
            c19435m.m53972u("booleans", c19430h3);
        }
        List<DateValueInput> listM146515a4 = src.m150480e().m146515a();
        if (listM146515a4 != null) {
            C19430h c19430h4 = new C19430h();
            for (DateValueInput dateValueInput : listM146515a4) {
                C19435m c19435m5 = new C19435m();
                c19435m5.m53975y("day", Integer.valueOf(dateValueInput.getValue().getDay()));
                c19435m5.m53975y("month", Integer.valueOf(dateValueInput.getValue().getMonth()));
                c19435m5.m53975y("year", Integer.valueOf(dateValueInput.getValue().getYear()));
                C19435m c19435m6 = new C19435m();
                c19435m6.m53962A("id", dateValueInput.getId());
                c19435m6.m53972u("value", c19435m5);
                c19430h4.m53950u(c19435m6);
            }
            c19435m.m53972u("dates", c19430h4);
        }
        List<RangeValueInput> listM146515a5 = src.m150481f().m146515a();
        if (listM146515a5 != null) {
            C19430h c19430h5 = new C19430h();
            for (RangeValueInput rangeValueInput : listM146515a5) {
                C19435m c19435m7 = new C19435m();
                c19435m7.m53962A("id", rangeValueInput.getId());
                c19435m7.m53975y("min", Integer.valueOf(rangeValueInput.getMin()));
                c19435m7.m53975y("max", Integer.valueOf(rangeValueInput.getMax()));
                c19430h5.m53950u(c19435m7);
            }
            c19435m.m53972u("ranges", c19430h5);
        }
        return c19435m;
    }
}
