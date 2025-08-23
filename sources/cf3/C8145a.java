package cf3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p723x0.C81234l;
import p723x0.InterfaceC81233k;
import p723x0.InterfaceC81235m;

/* compiled from: EGDSTeamBottomSheetModalDialogState.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR+\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u0005R\u0011\u0010\u0015\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\r¨\u0006\u0016"}, m122960d2 = {"Lcf3/a;", "", "", "initialVisible", "<init>", "(Z)V", "", PhoneLaunchActivity.TAG, "()V", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "<set-?>", "b", "Ln0/i1;", "e", "g", "_visible", "d", "visible", "search-experience_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cf3.a */
/* loaded from: classes9.dex */
public final class C8145a {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    @NotNull
    public static final InterfaceC81233k<C8145a, ?> f41807d = C81234l.m256829a(a.f41810d, b.f41811d);

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean initialVisible;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 _visible = C53513x2.m167685f(Boolean.FALSE, null, 2, null);

    /* compiled from: EGDSTeamBottomSheetModalDialogState.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lx0/m;", "Lcf3/a;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;Lcf3/a;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: cf3.a$a */
    public static final class a extends Lambda implements Function2<InterfaceC81235m, C8145a, Boolean> {

        /* renamed from: d */
        public static final a f41810d = new a();

        public a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull InterfaceC81235m Saver, @NotNull C8145a it) {
            Intrinsics.checkNotNullParameter(Saver, "$this$Saver");
            Intrinsics.checkNotNullParameter(it, "it");
            return Boolean.valueOf(it.m33438d());
        }
    }

    /* compiled from: EGDSTeamBottomSheetModalDialogState.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "Lcf3/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Z)Lcf3/a;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: cf3.a$b */
    public static final class b extends Lambda implements Function1<Boolean, C8145a> {

        /* renamed from: d */
        public static final b f41811d = new b();

        public b() {
            super(1);
        }

        /* renamed from: a */
        public final C8145a m33444a(boolean z14) {
            C8145a c8145a = new C8145a(false);
            c8145a.m33441g(z14);
            return c8145a;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C8145a invoke(Boolean bool) {
            return m33444a(bool.booleanValue());
        }
    }

    /* compiled from: EGDSTeamBottomSheetModalDialogState.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcf3/a$c;", "", "<init>", "()V", "Lx0/k;", "Lcf3/a;", "Saver", "Lx0/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lx0/k;", "search-experience_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: cf3.a$c, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC81233k<C8145a, ?> m33445a() {
            return C8145a.f41807d;
        }

        public Companion() {
        }
    }

    public C8145a(boolean z14) {
        this.initialVisible = z14;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getInitialVisible() {
        return this.initialVisible;
    }

    /* renamed from: d */
    public final boolean m33438d() {
        return m33439e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public final boolean m33439e() {
        return ((Boolean) this._visible.getValue()).booleanValue();
    }

    /* renamed from: f */
    public final void m33440f() {
        m33441g(false);
    }

    /* renamed from: g */
    public final void m33441g(boolean z14) {
        this._visible.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: h */
    public final void m33442h() {
        m33441g(true);
    }
}
