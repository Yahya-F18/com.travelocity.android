package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference2Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import md0.lp0;
import org.jetbrains.annotations.NotNull;
import p659v1.C77037v;
import p659v1.InterfaceC77038w;

/* compiled from: LoyaltyUniversalPopUpDialog.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR/\u0010\f\u001a\u00020\u0005*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\b\u0010\u0010\"\u0004\b\u0011\u0010\u0012R(\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0007\u001a\u0004\b\u0015\u0010\t\"\u0004\b\u0016\u0010\u000bR/\u0010\u0017\u001a\u00020\u0013*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00138F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0007\u001a\u0004\b\u0015\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Ltp1/u0;", "", "<init>", "()V", "Lv1/v;", "Lmd0/lp0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lv1/v;", "getSheetType", "()Lv1/v;", "setSheetType", "(Lv1/v;)V", "sheetType", "Lv1/w;", "<set-?>", "d", "(Lv1/w;)Lmd0/lp0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv1/w;Lmd0/lp0;)V", "", "e", "getWithToolbar", "setWithToolbar", "withToolbar", PhoneLaunchActivity.TAG, "(Lv1/w;)Z", "b", "(Lv1/w;Z)V", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tp1.u0 */
/* loaded from: classes18.dex */
public final class C73888u0 {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static C77037v<lp0> sheetType;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final C77037v sheetType;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static C77037v<Boolean> withToolbar;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final C77037v withToolbar;

    /* renamed from: g */
    public static final int f298521g;

    /* renamed from: b */
    public static final /* synthetic */ KProperty<Object>[] f298516b = {Reflection.m123845i(new MutablePropertyReference2Impl(C73888u0.class, "sheetType", "getSheetType(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Lcom/bex/graphqlmodels/type/EGDSSheetType;", 0)), Reflection.m123845i(new MutablePropertyReference2Impl(C73888u0.class, "withToolbar", "getWithToolbar(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 0))};

    /* renamed from: a */
    @NotNull
    public static final C73888u0 f298515a = new C73888u0();

    static {
        C77037v<lp0> c77037v = new C77037v<>("SheetType", null, 2, null);
        sheetType = c77037v;
        sheetType = c77037v;
        C77037v<Boolean> c77037v2 = new C77037v<>("WithToolbar", null, 2, null);
        withToolbar = c77037v2;
        withToolbar = c77037v2;
        f298521g = 8;
    }

    /* renamed from: a */
    public final void m233041a(@NotNull InterfaceC77038w interfaceC77038w, @NotNull lp0 lp0Var) {
        Intrinsics.checkNotNullParameter(interfaceC77038w, "<this>");
        Intrinsics.checkNotNullParameter(lp0Var, "<set-?>");
        sheetType.m241682d(interfaceC77038w, f298516b[0], lp0Var);
    }

    /* renamed from: b */
    public final void m233042b(@NotNull InterfaceC77038w interfaceC77038w, boolean z14) {
        Intrinsics.checkNotNullParameter(interfaceC77038w, "<this>");
        withToolbar.m241682d(interfaceC77038w, f298516b[1], Boolean.valueOf(z14));
    }
}
