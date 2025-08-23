package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NavOptions.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0019\u0018\u00002\u00020\u0001:\u0001\u001cB[\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\b\u0001\u0010\t\u001a\u00020\u0005\u0012\b\b\u0001\u0010\n\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0001\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000eBS\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0013J\r\u0010\u0016\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0013J\u001a\u0010\u0018\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001dR\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001dR\u0017\u0010\t\u001a\u00020\u00058\u0007¢\u0006\f\n\u0004\b\u0015\u0010 \u001a\u0004\b\u001c\u0010\u001bR\u0017\u0010\n\u001a\u00020\u00058\u0007¢\u0006\f\n\u0004\b\u0012\u0010 \u001a\u0004\b\u001e\u0010\u001bR\u0017\u0010\u000b\u001a\u00020\u00058\u0007¢\u0006\f\n\u0004\b\u0016\u0010 \u001a\u0004\b\u001f\u0010\u001bR\u0017\u0010\f\u001a\u00020\u00058\u0007¢\u0006\f\n\u0004\b\u0014\u0010 \u001a\u0004\b\"\u0010\u001bR(\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010#\u001a\u0004\u0018\u00010\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, m122960d2 = {"Li7/d0;", "", "", "singleTop", "restoreState", "", "popUpToId", "popUpToInclusive", "popUpToSaveState", "enterAnim", "exitAnim", "popEnterAnim", "popExitAnim", "<init>", "(ZZIZZIIII)V", "", "popUpToRoute", "(ZZLjava/lang/String;ZZIIII)V", "g", "()Z", "i", PhoneLaunchActivity.TAG, "h", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "e", "d", "<set-?>", "j", "Ljava/lang/String;", "getPopUpToRoute", "()Ljava/lang/String;", "navigation-common_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: i7.d0 */
/* loaded from: classes12.dex */
public final class C33725d0 {

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean singleTop;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean restoreState;

    /* renamed from: c, reason: from kotlin metadata */
    public final int popUpToId;

    /* renamed from: d, reason: from kotlin metadata */
    public final boolean popUpToInclusive;

    /* renamed from: e, reason: from kotlin metadata */
    public final boolean popUpToSaveState;

    /* renamed from: f, reason: from kotlin metadata */
    public final int enterAnim;

    /* renamed from: g, reason: from kotlin metadata */
    public final int exitAnim;

    /* renamed from: h, reason: from kotlin metadata */
    public final int popEnterAnim;

    /* renamed from: i, reason: from kotlin metadata */
    public final int popExitAnim;

    /* renamed from: j, reason: from kotlin metadata */
    public String popUpToRoute;

    /* compiled from: NavOptions.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007J+\u0010\u000e\u001a\u00020\u00002\b\b\u0001\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0012\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00002\b\b\u0001\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00002\b\b\u0001\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00002\b\b\u0001\u0010\u0019\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u0016J\u0017\u0010\u001c\u001a\u00020\u00002\b\b\u0001\u0010\u001b\u001a\u00020\n¢\u0006\u0004\b\u001c\u0010\u0016J\r\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010 R\u0016\u0010\b\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010 R\u0016\u0010\"\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010#R\u0016\u0010%\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010 R\u0016\u0010&\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010 R\u0016\u0010\u0014\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010!R\u0016\u0010\u0017\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010!R\u0016\u0010\u0019\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b'\u0010!R\u0016\u0010\u001b\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b(\u0010!¨\u0006)"}, m122960d2 = {"Li7/d0$a;", "", "<init>", "()V", "", "singleTop", "d", "(Z)Li7/d0$a;", "restoreState", "k", "", "destinationId", "inclusive", "saveState", "g", "(IZZ)Li7/d0$a;", "", PlaceTypes.ROUTE, "h", "(Ljava/lang/String;ZZ)Li7/d0$a;", "enterAnim", "b", "(I)Li7/d0$a;", "exitAnim", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "popEnterAnim", "e", "popExitAnim", PhoneLaunchActivity.TAG, "Li7/d0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Li7/d0;", "Z", "I", "popUpToId", "Ljava/lang/String;", "popUpToRoute", "popUpToInclusive", "popUpToSaveState", "i", "j", "navigation-common_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: i7.d0$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        public boolean singleTop;

        /* renamed from: b, reason: from kotlin metadata */
        public boolean restoreState;

        /* renamed from: d, reason: from kotlin metadata */
        public String popUpToRoute;

        /* renamed from: e, reason: from kotlin metadata */
        public boolean popUpToInclusive;

        /* renamed from: f, reason: from kotlin metadata */
        public boolean popUpToSaveState;

        /* renamed from: c, reason: from kotlin metadata */
        public int popUpToId = -1;

        /* renamed from: g, reason: from kotlin metadata */
        public int enterAnim = -1;

        /* renamed from: h, reason: from kotlin metadata */
        public int exitAnim = -1;

        /* renamed from: i, reason: from kotlin metadata */
        public int popEnterAnim = -1;

        /* renamed from: j, reason: from kotlin metadata */
        public int popExitAnim = -1;

        /* renamed from: i */
        public static /* synthetic */ a m100070i(a aVar, int i14, boolean z14, boolean z15, int i15, Object obj) {
            if ((i15 & 4) != 0) {
                z15 = false;
            }
            return aVar.m100078g(i14, z14, z15);
        }

        /* renamed from: j */
        public static /* synthetic */ a m100071j(a aVar, String str, boolean z14, boolean z15, int i14, Object obj) {
            if ((i14 & 4) != 0) {
                z15 = false;
            }
            return aVar.m100079h(str, z14, z15);
        }

        @NotNull
        /* renamed from: a */
        public final C33725d0 m100072a() {
            String str = this.popUpToRoute;
            return str != null ? new C33725d0(this.singleTop, this.restoreState, str, this.popUpToInclusive, this.popUpToSaveState, this.enterAnim, this.exitAnim, this.popEnterAnim, this.popExitAnim) : new C33725d0(this.singleTop, this.restoreState, this.popUpToId, this.popUpToInclusive, this.popUpToSaveState, this.enterAnim, this.exitAnim, this.popEnterAnim, this.popExitAnim);
        }

        @NotNull
        /* renamed from: b */
        public final a m100073b(int enterAnim) {
            this.enterAnim = enterAnim;
            return this;
        }

        @NotNull
        /* renamed from: c */
        public final a m100074c(int exitAnim) {
            this.exitAnim = exitAnim;
            return this;
        }

        @NotNull
        /* renamed from: d */
        public final a m100075d(boolean singleTop) {
            this.singleTop = singleTop;
            return this;
        }

        @NotNull
        /* renamed from: e */
        public final a m100076e(int popEnterAnim) {
            this.popEnterAnim = popEnterAnim;
            return this;
        }

        @NotNull
        /* renamed from: f */
        public final a m100077f(int popExitAnim) {
            this.popExitAnim = popExitAnim;
            return this;
        }

        @JvmOverloads
        @NotNull
        /* renamed from: g */
        public final a m100078g(int destinationId, boolean inclusive, boolean saveState) {
            this.popUpToId = destinationId;
            this.popUpToRoute = null;
            this.popUpToInclusive = inclusive;
            this.popUpToSaveState = saveState;
            return this;
        }

        @JvmOverloads
        @NotNull
        /* renamed from: h */
        public final a m100079h(String route, boolean inclusive, boolean saveState) {
            this.popUpToRoute = route;
            this.popUpToId = -1;
            this.popUpToInclusive = inclusive;
            this.popUpToSaveState = saveState;
            return this;
        }

        @NotNull
        /* renamed from: k */
        public final a m100080k(boolean restoreState) {
            this.restoreState = restoreState;
            return this;
        }
    }

    public C33725d0(boolean z14, boolean z15, int i14, boolean z16, boolean z17, int i15, int i16, int i17, int i18) {
        this.singleTop = z14;
        this.restoreState = z15;
        this.popUpToId = i14;
        this.popUpToInclusive = z16;
        this.popUpToSaveState = z17;
        this.enterAnim = i15;
        this.exitAnim = i16;
        this.popEnterAnim = i17;
        this.popExitAnim = i18;
    }

    /* renamed from: a, reason: from getter */
    public final int getEnterAnim() {
        return this.enterAnim;
    }

    /* renamed from: b, reason: from getter */
    public final int getExitAnim() {
        return this.exitAnim;
    }

    /* renamed from: c, reason: from getter */
    public final int getPopEnterAnim() {
        return this.popEnterAnim;
    }

    /* renamed from: d, reason: from getter */
    public final int getPopExitAnim() {
        return this.popExitAnim;
    }

    /* renamed from: e, reason: from getter */
    public final int getPopUpToId() {
        return this.popUpToId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other != null && Intrinsics.m123810e(C33725d0.class, other.getClass())) {
            C33725d0 c33725d0 = (C33725d0) other;
            if (this.singleTop == c33725d0.singleTop && this.restoreState == c33725d0.restoreState && this.popUpToId == c33725d0.popUpToId && Intrinsics.m123810e(this.popUpToRoute, c33725d0.popUpToRoute) && this.popUpToInclusive == c33725d0.popUpToInclusive && this.popUpToSaveState == c33725d0.popUpToSaveState && this.enterAnim == c33725d0.enterAnim && this.exitAnim == c33725d0.exitAnim && this.popEnterAnim == c33725d0.popEnterAnim && this.popExitAnim == c33725d0.popExitAnim) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getPopUpToInclusive() {
        return this.popUpToInclusive;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getSingleTop() {
        return this.singleTop;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getPopUpToSaveState() {
        return this.popUpToSaveState;
    }

    public int hashCode() {
        int i14 = (((((getSingleTop() ? 1 : 0) * 31) + (getRestoreState() ? 1 : 0)) * 31) + this.popUpToId) * 31;
        String str = this.popUpToRoute;
        return ((((((((((((i14 + (str != null ? str.hashCode() : 0)) * 31) + (getPopUpToInclusive() ? 1 : 0)) * 31) + (getPopUpToSaveState() ? 1 : 0)) * 31) + this.enterAnim) * 31) + this.exitAnim) * 31) + this.popEnterAnim) * 31) + this.popExitAnim;
    }

    /* renamed from: i, reason: from getter */
    public final boolean getRestoreState() {
        return this.restoreState;
    }

    public C33725d0(boolean z14, boolean z15, String str, boolean z16, boolean z17, int i14, int i15, int i16, int i17) {
        this(z14, z15, C33752u.INSTANCE.m100399a(str).hashCode(), z16, z17, i14, i15, i16, i17);
        this.popUpToRoute = str;
    }
}
