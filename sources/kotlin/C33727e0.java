package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.C33725d0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: NavOptionsBuilder.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u000b\u001a\u00020\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0019\b\u0002\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t¢\u0006\u0004\b\u000b\u0010\fJ0\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0019\b\u0002\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t¢\u0006\u0004\b\u000f\u0010\u0010J&\u0010\u0013\u001a\u00020\b2\u0017\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0019R\"\u0010!\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R*\u0010%\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u001b8F@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u001c\u001a\u0004\b#\u0010\u001e\"\u0004\b$\u0010 R*\u0010,\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u00048\u0006@@X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R.\u00103\u001a\u0004\u0018\u00010\r2\b\u0010&\u001a\u0004\u0018\u00010\r8\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u0016\u00104\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001cR\u0016\u00105\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010\u001c¨\u00066"}, m122960d2 = {"Li7/e0;", "", "<init>", "()V", "", "id", "Lkotlin/Function1;", "Li7/m0;", "", "Lkotlin/ExtensionFunctionType;", "popUpToBuilder", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ILkotlin/jvm/functions/Function1;)V", "", PlaceTypes.ROUTE, "d", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Li7/d;", "animBuilder", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function1;)V", "Li7/d0;", "b", "()Li7/d0;", "Li7/d0$a;", "Li7/d0$a;", "builder", "", "Z", "getLaunchSingleTop", "()Z", PhoneLaunchActivity.TAG, "(Z)V", "launchSingleTop", "<set-?>", "getRestoreState", "i", "restoreState", "value", "I", "getPopUpToId", "()I", "g", "(I)V", "popUpToId", "e", "Ljava/lang/String;", "getPopUpToRoute", "()Ljava/lang/String;", "h", "(Ljava/lang/String;)V", "popUpToRoute", "inclusive", "saveState", "navigation-common_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: i7.e0 */
/* loaded from: classes12.dex */
public final class C33727e0 {

    /* renamed from: b, reason: from kotlin metadata */
    public boolean launchSingleTop;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean restoreState;

    /* renamed from: e, reason: from kotlin metadata */
    public String popUpToRoute;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean inclusive;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean saveState;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C33725d0.a builder = new C33725d0.a();

    /* renamed from: d, reason: from kotlin metadata */
    public int popUpToId = -1;

    /* compiled from: NavOptionsBuilder.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Li7/m0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Li7/m0;)V"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: i7.e0$a */
    public static final class a extends Lambda implements Function1<C33743m0, Unit> {

        /* renamed from: d */
        public static final a f127378d = new a();

        public a() {
            super(1);
        }

        /* renamed from: a */
        public final void m100090a(@NotNull C33743m0 c33743m0) {
            Intrinsics.checkNotNullParameter(c33743m0, "$this$null");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C33743m0 c33743m0) {
            m100090a(c33743m0);
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public static /* synthetic */ void m100081e(C33727e0 c33727e0, String str, Function1 function1, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            function1 = a.f127378d;
        }
        c33727e0.m100085d(str, function1);
    }

    /* renamed from: a */
    public final void m100082a(@NotNull Function1<? super C33724d, Unit> animBuilder) {
        Intrinsics.checkNotNullParameter(animBuilder, "animBuilder");
        C33724d c33724d = new C33724d();
        animBuilder.invoke(c33724d);
        this.builder.m100073b(c33724d.getEnter()).m100074c(c33724d.getExit()).m100076e(c33724d.getPopEnter()).m100077f(c33724d.getPopExit());
    }

    @NotNull
    /* renamed from: b */
    public final C33725d0 m100083b() {
        C33725d0.a aVar = this.builder;
        aVar.m100075d(this.launchSingleTop);
        aVar.m100080k(this.restoreState);
        String str = this.popUpToRoute;
        if (str != null) {
            aVar.m100079h(str, this.inclusive, this.saveState);
        } else {
            aVar.m100078g(this.popUpToId, this.inclusive, this.saveState);
        }
        return aVar.m100072a();
    }

    /* renamed from: c */
    public final void m100084c(int id4, @NotNull Function1<? super C33743m0, Unit> popUpToBuilder) {
        Intrinsics.checkNotNullParameter(popUpToBuilder, "popUpToBuilder");
        m100087g(id4);
        m100088h(null);
        C33743m0 c33743m0 = new C33743m0();
        popUpToBuilder.invoke(c33743m0);
        this.inclusive = c33743m0.getInclusive();
        this.saveState = c33743m0.getSaveState();
    }

    /* renamed from: d */
    public final void m100085d(@NotNull String route, @NotNull Function1<? super C33743m0, Unit> popUpToBuilder) {
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(popUpToBuilder, "popUpToBuilder");
        m100088h(route);
        m100087g(-1);
        C33743m0 c33743m0 = new C33743m0();
        popUpToBuilder.invoke(c33743m0);
        this.inclusive = c33743m0.getInclusive();
        this.saveState = c33743m0.getSaveState();
    }

    /* renamed from: f */
    public final void m100086f(boolean z14) {
        this.launchSingleTop = z14;
    }

    /* renamed from: g */
    public final void m100087g(int i14) {
        this.popUpToId = i14;
        this.inclusive = false;
    }

    /* renamed from: h */
    public final void m100088h(String str) {
        if (str != null) {
            if (StringsKt.m130339n0(str)) {
                throw new IllegalArgumentException("Cannot pop up to an empty route");
            }
            this.popUpToRoute = str;
            this.inclusive = false;
        }
    }

    /* renamed from: i */
    public final void m100089i(boolean z14) {
        this.restoreState = z14;
    }
}
