package androidx.compose.material3.internal;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3291a0;
import androidx.compose.p019ui.layout.InterfaceC3338r;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42754c;
import p396l2.C42759h;

/* compiled from: TextFieldImpl.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0005\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0004\"\u001a\u0010\u000b\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u001a\u0010\u0011\u001a\u00020\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u001a\u0010\u0012\u001a\u00020\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u000e\u001a\u0004\b\u0007\u0010\u0010\"\u001a\u0010\u0014\u001a\u00020\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010\"\u001a\u0010\u0016\u001a\u00020\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u0015\u0010\u0010\"\u001a\u0010\u0018\u001a\u00020\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u0017\u0010\u0010\"\u001a\u0010\u001b\u001a\u00020\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u000e\u001a\u0004\b\u001a\u0010\u0010\"\u001a\u0010\u001e\u001a\u00020\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u000e\u001a\u0004\b\u001d\u0010\u0010\"\u001a\u0010$\u001a\u00020\u001f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u001a\u0010(\u001a\u0004\u0018\u00010&*\u00020%8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010'¨\u0006,²\u0006\f\u0010*\u001a\u00020)8\nX\u008a\u0084\u0002²\u0006\f\u0010+\u001a\u00020)8\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/layout/c1;", "placeable", "", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/layout/c1;)I", "e", "Ll2/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "J", "d", "()J", "ZeroConstraints", "Ll2/h;", "b", "F", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()F", "TextFieldPadding", "HorizontalIconPadding", "getSupportingTopPadding", "SupportingTopPadding", "getPrefixSuffixTextPadding", "PrefixSuffixTextPadding", "getMinTextLineHeight", "MinTextLineHeight", "g", "getMinFocusedLabelLineHeight", "MinFocusedLabelLineHeight", "h", "getMinSupportingTextLineHeight", "MinSupportingTextLineHeight", "Landroidx/compose/ui/Modifier;", "i", "Landroidx/compose/ui/Modifier;", "getIconDefaultSizeModifier", "()Landroidx/compose/ui/Modifier;", "IconDefaultSizeModifier", "Landroidx/compose/ui/layout/r;", "", "(Landroidx/compose/ui/layout/r;)Ljava/lang/Object;", "layoutId", "", "showPlaceholder", "showPrefixSuffix", "material3_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material3.internal.s */
/* loaded from: classes.dex */
public final class C2968s {

    /* renamed from: b */
    public static final float f17053b;

    /* renamed from: g */
    public static final float f17058g;

    /* renamed from: h */
    public static final float f17059h;

    /* renamed from: i */
    @NotNull
    public static final Modifier f17060i;

    /* renamed from: a */
    public static final long f17052a = C42754c.m134739a(0, 0, 0, 0);

    /* renamed from: c */
    public static final float f17054c = C42759h.m134762p(12);

    /* renamed from: d */
    public static final float f17055d = C42759h.m134762p(4);

    /* renamed from: e */
    public static final float f17056e = C42759h.m134762p(2);

    /* renamed from: f */
    public static final float f17057f = C42759h.m134762p(24);

    static {
        float f14 = 16;
        f17053b = C42759h.m134762p(f14);
        f17058g = C42759h.m134762p(f14);
        f17059h = C42759h.m134762p(f14);
        float f15 = 48;
        f17060i = C2043r1.m7566a(Modifier.INSTANCE, C42759h.m134762p(f15), C42759h.m134762p(f15));
    }

    /* renamed from: a */
    public static final float m11880a() {
        return f17054c;
    }

    /* renamed from: b */
    public static final Object m11881b(@NotNull InterfaceC3338r interfaceC3338r) {
        Object objMo14135a = interfaceC3338r.mo14135a();
        InterfaceC3291a0 interfaceC3291a0 = objMo14135a instanceof InterfaceC3291a0 ? (InterfaceC3291a0) objMo14135a : null;
        if (interfaceC3291a0 != null) {
            return interfaceC3291a0.getLayoutId();
        }
        return null;
    }

    /* renamed from: c */
    public static final float m11882c() {
        return f17053b;
    }

    /* renamed from: d */
    public static final long m11883d() {
        return f17052a;
    }

    /* renamed from: e */
    public static final int m11884e(AbstractC3298c1 abstractC3298c1) {
        if (abstractC3298c1 != null) {
            return abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
        }
        return 0;
    }

    /* renamed from: f */
    public static final int m11885f(AbstractC3298c1 abstractC3298c1) {
        if (abstractC3298c1 != null) {
            return abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
        }
        return 0;
    }
}
