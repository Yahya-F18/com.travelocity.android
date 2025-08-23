package com.expedia.bookings.itin.utils.navigation;

import com.google.gson.AbstractC19433k;
import com.google.gson.C19435m;
import com.google.gson.InterfaceC19431i;
import com.google.gson.InterfaceC19432j;
import com.google.gson.InterfaceC19438p;
import com.google.gson.InterfaceC19439q;
import com.google.gson.JsonParseException;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinIdentifierDeserializer.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifierDeserializer;", "Lcom/google/gson/q;", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "Lcom/google/gson/j;", "<init>", "()V", "itinIdentifier", "Ljava/lang/reflect/Type;", "typeOfSrc", "Lcom/google/gson/p;", "context", "Lcom/google/gson/k;", "serialize", "(Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;Ljava/lang/reflect/Type;Lcom/google/gson/p;)Lcom/google/gson/k;", TypeaheadConstants.RESPONSE_FORMAT, "typeOfT", "Lcom/google/gson/i;", "deserialize", "(Lcom/google/gson/k;Ljava/lang/reflect/Type;Lcom/google/gson/i;)Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "", "CLASSNAME", "Ljava/lang/String;", "DATA", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ItinIdentifierDeserializer implements InterfaceC19439q<ItinIdentifier>, InterfaceC19432j<ItinIdentifier> {
    public static final int $stable = 0;

    @NotNull
    private final String CLASSNAME = "CLASSNAME";

    @NotNull
    private final String DATA = "DATA";

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.InterfaceC19432j
    @NotNull
    public ItinIdentifier deserialize(@NotNull AbstractC19433k json, @NotNull Type typeOfT, @NotNull InterfaceC19431i context) throws JsonParseException, ClassNotFoundException {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
        Intrinsics.checkNotNullParameter(context, "context");
        C19435m c19435mM53956k = json.m53956k();
        Object objMo53954a = context.mo53954a(c19435mM53956k.m53965D(this.DATA), Class.forName(c19435mM53956k.m53965D(this.CLASSNAME).mo53949o()));
        Intrinsics.checkNotNullExpressionValue(objMo53954a, "deserialize(...)");
        return (ItinIdentifier) objMo53954a;
    }

    @Override // com.google.gson.InterfaceC19439q
    @NotNull
    public AbstractC19433k serialize(@NotNull ItinIdentifier itinIdentifier, @NotNull Type typeOfSrc, @NotNull InterfaceC19438p context) {
        Intrinsics.checkNotNullParameter(itinIdentifier, "itinIdentifier");
        Intrinsics.checkNotNullParameter(typeOfSrc, "typeOfSrc");
        Intrinsics.checkNotNullParameter(context, "context");
        C19435m c19435m = new C19435m();
        c19435m.m53962A(this.CLASSNAME, itinIdentifier.getClass().getName());
        c19435m.m53972u(this.DATA, context.serialize(itinIdentifier));
        return c19435m;
    }
}
