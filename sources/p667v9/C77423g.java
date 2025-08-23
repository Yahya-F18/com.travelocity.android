package p667v9;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference2Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p659v1.C77037v;
import p659v1.InterfaceC77038w;

/* compiled from: SemanticsUtils.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR/\u0010\u0013\u001a\u00020\u0005*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010*\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Lv9/g;", "", "<init>", "()V", "Lv1/v;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lv1/v;", "getLineCountKey", "()Lv1/v;", "LineCountKey", "Lv1/w;", "<set-?>", "getLineCountVal", "(Lv1/w;)I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv1/w;I)V", "getLineCountVal$delegate", "(Lv9/g;Lv1/w;)Ljava/lang/Object;", "lineCountVal", "showkase_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: v9.g */
/* loaded from: classes12.dex */
public final class C77423g {

    /* renamed from: b */
    public static final /* synthetic */ KProperty<Object>[] f314587b = {Reflection.m123845i(new MutablePropertyReference2Impl(C77423g.class, "lineCountVal", "getLineCountVal(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 0))};

    /* renamed from: a */
    @NotNull
    public static final C77423g f314586a = new C77423g();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<Integer> LineCountKey = new C77037v<>("lineCount", null, 2, null);

    /* renamed from: d */
    public static final int f314589d = C77037v.f312934d;

    /* renamed from: a */
    public final void m242886a(@NotNull InterfaceC77038w interfaceC77038w, int i14) {
        Intrinsics.checkNotNullParameter(interfaceC77038w, "<this>");
        LineCountKey.m241682d(interfaceC77038w, f314587b[0], Integer.valueOf(i14));
    }
}
