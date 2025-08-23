package androidx.constraintlayout.compose;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p593s2.C67056e;
import p593s2.C67059h;

/* compiled from: ConstraintSetParser.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ=\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010\u001e\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001cj\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u001d2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u001fJ-\u0010!\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0016\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u00040\u001cj\b\u0012\u0004\u0012\u00020\u0004`\u001d¢\u0006\u0004\b!\u0010\"R0\u0010&\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060#j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006`$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010%R0\u0010(\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020'0#j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020'`$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010%RP\u0010)\u001a>\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00040\u001cj\b\u0012\u0004\u0012\u00020\u0004`\u001d0#j\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00040\u001cj\b\u0012\u0004\u0012\u00020\u0004`\u001d`$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010%¨\u0006*"}, m122960d2 = {"Landroidx/constraintlayout/compose/k0;", "", "<init>", "()V", "", "elementName", "", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "e", "(Ljava/lang/String;I)V", "", "start", "incrementBy", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;FF)V", UrlParamsAndKeys.originKey, UrlParamsAndKeys.destinationKey, "step", "prefix", "postfix", "d", "(Ljava/lang/String;FFFLjava/lang/String;Ljava/lang/String;)V", "value", "g", "(Ljava/lang/String;F)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)F", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "b", "(Ljava/lang/String;)Ljava/util/ArrayList;", "elements", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Ljava/util/ArrayList;)V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "margins", "Landroidx/constraintlayout/compose/d0;", "generators", "arrayIds", "compose_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: androidx.constraintlayout.compose.k0 */
/* loaded from: classes.dex */
public final class C3671k0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final HashMap<String, Integer> margins = new HashMap<>();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final HashMap<String, InterfaceC3657d0> generators = new HashMap<>();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final HashMap<String, ArrayList<String>> arrayIds = new HashMap<>();

    /* renamed from: a */
    public final float m15697a(@NotNull Object elementName) {
        Intrinsics.checkNotNullParameter(elementName, "elementName");
        if (!(elementName instanceof C67059h)) {
            if (elementName instanceof C67056e) {
                return ((C67056e) elementName).mo210233k();
            }
            return 0.0f;
        }
        String strM210230b = ((C67059h) elementName).m210230b();
        if (this.generators.containsKey(strM210230b)) {
            InterfaceC3657d0 interfaceC3657d0 = this.generators.get(strM210230b);
            Intrinsics.m123812g(interfaceC3657d0);
            return interfaceC3657d0.getValue();
        }
        if (!this.margins.containsKey(strM210230b)) {
            return 0.0f;
        }
        Intrinsics.m123812g(this.margins.get(strM210230b));
        return r1.intValue();
    }

    /* renamed from: b */
    public final ArrayList<String> m15698b(@NotNull String elementName) {
        Intrinsics.checkNotNullParameter(elementName, "elementName");
        if (this.arrayIds.containsKey(elementName)) {
            return this.arrayIds.get(elementName);
        }
        return null;
    }

    /* renamed from: c */
    public final void m15699c(@NotNull String elementName, float start, float incrementBy) {
        Intrinsics.checkNotNullParameter(elementName, "elementName");
        if (this.generators.containsKey(elementName) && (this.generators.get(elementName) instanceof C3675m0)) {
            return;
        }
        this.generators.put(elementName, new C3659e0(start, incrementBy));
    }

    /* renamed from: d */
    public final void m15700d(@NotNull String elementName, float from, float to4, float step, @NotNull String prefix, @NotNull String postfix) {
        Intrinsics.checkNotNullParameter(elementName, "elementName");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(postfix, "postfix");
        if (this.generators.containsKey(elementName) && (this.generators.get(elementName) instanceof C3675m0)) {
            return;
        }
        C3655c0 c3655c0 = new C3655c0(from, to4, step, prefix, postfix);
        this.generators.put(elementName, c3655c0);
        this.arrayIds.put(elementName, c3655c0.m15626a());
    }

    /* renamed from: e */
    public final void m15701e(@NotNull String elementName, int element) {
        Intrinsics.checkNotNullParameter(elementName, "elementName");
        this.margins.put(elementName, Integer.valueOf(element));
    }

    /* renamed from: f */
    public final void m15702f(@NotNull String elementName, @NotNull ArrayList<String> elements) {
        Intrinsics.checkNotNullParameter(elementName, "elementName");
        Intrinsics.checkNotNullParameter(elements, "elements");
        this.arrayIds.put(elementName, elements);
    }

    /* renamed from: g */
    public final void m15703g(@NotNull String elementName, float value) {
        Intrinsics.checkNotNullParameter(elementName, "elementName");
        this.generators.put(elementName, new C3675m0(value));
    }
}
