package ea3;

import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fc3.DayState;
import java.time.LocalDate;
import java.util.List;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import ra3.EnumC63917a;
import ra3.EnumC63918b;
import ra3.EnumC63919c;
import ra3.EnumC63921e;
import zb3.C87079o;

/* compiled from: EGDSDefaultDay.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a'\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lfc3/b;", "dayState", "", "enabled", "Lzb3/o;", "subtext", "Lra3/e;", "dayNumberTheme", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lfc3/b;ZLzb3/o;Lra3/e;Landroidx/compose/runtime/a;II)V", "Lra3/c;", "e", "(Lfc3/b;)Lra3/c;", "isEnabled", "Lra3/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ZLfc3/b;)Lra3/b;", "Ljava/time/LocalDate;", "today", "d", "(ZLfc3/b;Ljava/time/LocalDate;)Lra3/b;", "Lra3/a;", "b", "(Lfc3/b;)Lra3/a;", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ea3.b */
/* loaded from: classes7.dex */
public final class C24398b {

    /* compiled from: EGDSDefaultDay.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ea3.b$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DayState f86791d;

        /* renamed from: e */
        public final /* synthetic */ boolean f86792e;

        /* renamed from: f */
        public final /* synthetic */ EnumC63921e f86793f;

        /* renamed from: g */
        public final /* synthetic */ int f86794g;

        /* renamed from: h */
        public final /* synthetic */ int f86795h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(DayState dayState, boolean z14, C87079o c87079o, EnumC63921e enumC63921e, int i14, int i15) {
            super(2);
            this.f86791d = dayState;
            this.f86792e = z14;
            this.f86793f = enumC63921e;
            this.f86794g = i14;
            this.f86795h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C24398b.m72131a(this.f86791d, this.f86792e, null, this.f86793f, interfaceC3048a, C53512x1.m167679a(this.f86794g | 1), this.f86795h);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m72131a(@org.jetbrains.annotations.NotNull fc3.DayState r15, boolean r16, zb3.C87079o r17, ra3.EnumC63921e r18, androidx.compose.runtime.InterfaceC3048a r19, int r20, int r21) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ea3.C24398b.m72131a(fc3.b, boolean, zb3.o, ra3.e, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b */
    public static final EnumC63917a m72132b(DayState dayState) {
        List<LocalDate> listM72622b = dayState.getSelectionState().getSelection().m72622b();
        LocalDate date = dayState.getDate();
        return dayState.m80093e() ? (Intrinsics.m123810e(date, CollectionsKt.firstOrNull(listM72622b)) || Intrinsics.m123810e(date, CollectionsKt.m123306I0(listM72622b))) ? EnumC63917a.f254859f : EnumC63917a.f254858e : EnumC63917a.f254857d;
    }

    /* renamed from: c */
    public static final EnumC63918b m72133c(boolean z14, DayState dayState) {
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        return m72134d(z14, dayState, localDateNow);
    }

    @NotNull
    /* renamed from: d */
    public static final EnumC63918b m72134d(boolean z14, @NotNull DayState dayState, @NotNull LocalDate today) {
        Intrinsics.checkNotNullParameter(dayState, "dayState");
        Intrinsics.checkNotNullParameter(today, "today");
        return dayState.getDate().isEqual(today) ? EnumC63918b.f254864f : (z14 && dayState.getIsFromCurrentMonth()) ? EnumC63918b.f254862d : EnumC63918b.f254863e;
    }

    /* renamed from: e */
    public static final EnumC63919c m72135e(DayState dayState) {
        return dayState.m80094f() ? EnumC63919c.f254870f : EnumC63919c.f254868d;
    }
}
