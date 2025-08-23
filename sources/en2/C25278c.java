package en2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p723x0.C81224b;
import p723x0.InterfaceC81233k;
import p723x0.InterfaceC81235m;
import sb3.Option;

/* compiled from: OptionSaver.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\"%\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m122960d2 = {"Lx0/k;", "Lsb3/t;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lx0/k;", "e", "()Lx0/k;", "OptionSaver", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: en2.c */
/* loaded from: classes2.dex */
public final class C25278c {

    /* renamed from: a */
    @NotNull
    public static final InterfaceC81233k<Option, Object> f91129a;

    static {
        final String str = PillElement.JSON_PROPERTY_LABEL;
        final String str2 = ConditionArgument.JSON_PROPERTY_IDENTIFIER;
        f91129a = C81224b.m256789a(new Function2() { // from class: en2.a
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C25278c.m75009c(str, str2, (InterfaceC81235m) obj, (Option) obj2);
            }
        }, new Function1() { // from class: en2.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C25278c.m75010d(str, str2, (Map) obj);
            }
        });
    }

    /* renamed from: c */
    public static final Map m75009c(String str, String str2, InterfaceC81235m mapSaver, Option option) {
        Intrinsics.checkNotNullParameter(mapSaver, "$this$mapSaver");
        return C41077t.m123594n(TuplesKt.m122991a(str, option != null ? option.getLabel() : null), TuplesKt.m122991a(str2, option != null ? option.getIdentifier() : null));
    }

    /* renamed from: d */
    public static final Option m75010d(String str, String str2, Map it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object obj = it.get(str);
        String str3 = obj instanceof String ? (String) obj : null;
        if (str3 == null) {
            str3 = "";
        }
        Object obj2 = it.get(str2);
        String str4 = obj2 instanceof String ? (String) obj2 : null;
        return new Option(str3, str4 != null ? str4 : "");
    }

    @NotNull
    /* renamed from: e */
    public static final InterfaceC81233k<Option, Object> m75011e() {
        return f91129a;
    }
}
