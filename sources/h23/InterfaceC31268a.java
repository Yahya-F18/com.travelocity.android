package h23;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.universalloginv2.navigation.ULScreensKt;
import com.google.android.gms.common.Scopes;
import d23.EnumC21203e;
import g23.MigrationIdentifiers;
import g23.MigrationParams;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import o03.SessionAction;
import org.jetbrains.annotations.NotNull;
import t03.EnumC71299a;
import t03.ULLoyaltyMembershipInfo;
import t03.ULProfile;
import x03.IdentityAccountTakeOverInput;

/* compiled from: SharedUICallbackActions.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\b\u0002\u0003\u0004\u0005\u0006\u0007\b\t\u0082\u0001\b\n\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lh23/a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "g", "h", "Lh23/a$a;", "Lh23/a$b;", "Lh23/a$c;", "Lh23/a$d;", "Lh23/a$e;", "Lh23/a$f;", "Lh23/a$g;", "Lh23/a$h;", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: h23.a */
/* loaded from: classes3.dex */
public interface InterfaceC31268a {

    /* compiled from: SharedUICallbackActions.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lh23/a$a;", "Lh23/a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: h23.a$a */
    public static final /* data */ class a implements InterfaceC31268a {

        /* renamed from: a */
        @NotNull
        public static final a f117115a = new a();

        public boolean equals(Object other) {
            return this == other || (other instanceof a);
        }

        public int hashCode() {
            return -1749023661;
        }

        @NotNull
        public String toString() {
            return "Back";
        }
    }

    /* compiled from: SharedUICallbackActions.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lh23/a$d;", "Lh23/a;", "", "url", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: h23.a$d, reason: from toString */
    public static final /* data */ class GoToWebView implements InterfaceC31268a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String url;

        public GoToWebView(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GoToWebView) && Intrinsics.m123810e(this.url, ((GoToWebView) other).url);
        }

        public int hashCode() {
            return this.url.hashCode();
        }

        @NotNull
        public String toString() {
            return "GoToWebView(url=" + this.url + ")";
        }
    }

    /* compiled from: SharedUICallbackActions.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lh23/a$e;", "Lh23/a;", "Lg23/b;", "migrationParams", "<init>", "(Lg23/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lg23/b;", "()Lg23/b;", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: h23.a$e, reason: from toString */
    public static final /* data */ class LoadULSDUIScreen implements InterfaceC31268a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final MigrationParams migrationParams;

        public LoadULSDUIScreen(@NotNull MigrationParams migrationParams) {
            Intrinsics.checkNotNullParameter(migrationParams, "migrationParams");
            this.migrationParams = migrationParams;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final MigrationParams getMigrationParams() {
            return this.migrationParams;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LoadULSDUIScreen) && Intrinsics.m123810e(this.migrationParams, ((LoadULSDUIScreen) other).migrationParams);
        }

        public int hashCode() {
            return this.migrationParams.hashCode();
        }

        @NotNull
        public String toString() {
            return "LoadULSDUIScreen(migrationParams=" + this.migrationParams + ")";
        }
    }

    /* compiled from: SharedUICallbackActions.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lh23/a$f;", "Lh23/a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: h23.a$f */
    public static final /* data */ class f implements InterfaceC31268a {

        /* renamed from: a */
        @NotNull
        public static final f f117134a = new f();

        public boolean equals(Object other) {
            return this == other || (other instanceof f);
        }

        public int hashCode() {
            return 2106969283;
        }

        @NotNull
        public String toString() {
            return "NoAction";
        }
    }

    /* compiled from: SharedUICallbackActions.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lh23/a$g;", "Lh23/a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: h23.a$g */
    public static final /* data */ class g implements InterfaceC31268a {

        /* renamed from: a */
        @NotNull
        public static final g f117135a = new g();

        public boolean equals(Object other) {
            return this == other || (other instanceof g);
        }

        public int hashCode() {
            return -1748507413;
        }

        @NotNull
        public String toString() {
            return "Skip";
        }
    }

    /* compiled from: SharedUICallbackActions.kt */
    @Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R)\u0010\u0019\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\r\u0012\u0004\u0012\u00020\u00150\u00138\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00150\u001a8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b\u000e\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"Lh23/a$h;", "Lh23/a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "b", "()Ljava/util/List;", "list", "Lkotlin/Function1;", "Lx03/p0;", "", "Lkotlin/jvm/functions/Function1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lkotlin/jvm/functions/Function1;", "success", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "error", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: h23.a$h, reason: from toString */
    public static final /* data */ class VerifyAtos implements InterfaceC31268a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Object> list;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Function1<List<IdentityAccountTakeOverInput>, Unit> success;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Function0<Unit> error;

        @NotNull
        /* renamed from: a */
        public final Function0<Unit> m93205a() {
            return this.error;
        }

        /* renamed from: b */
        public final List<Object> m93206b() {
            return this.list;
        }

        @NotNull
        /* renamed from: c */
        public final Function1<List<IdentityAccountTakeOverInput>, Unit> m93207c() {
            return this.success;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VerifyAtos)) {
                return false;
            }
            VerifyAtos verifyAtos = (VerifyAtos) other;
            return Intrinsics.m123810e(this.list, verifyAtos.list) && Intrinsics.m123810e(this.success, verifyAtos.success) && Intrinsics.m123810e(this.error, verifyAtos.error);
        }

        public int hashCode() {
            List<Object> list = this.list;
            return ((((list == null ? 0 : list.hashCode()) * 31) + this.success.hashCode()) * 31) + this.error.hashCode();
        }

        @NotNull
        public String toString() {
            return "VerifyAtos(list=" + this.list + ", success=" + this.success + ", error=" + this.error + ")";
        }
    }

    /* compiled from: SharedUICallbackActions.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u0019\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b\u001f\u0010\u000eR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001b\u0010 \u001a\u0004\b\u001e\u0010!¨\u0006\""}, m122960d2 = {"Lh23/a$c;", "Lh23/a;", "", "context", "Ld23/e;", "screen", "fromScreen", "email", "phoneNumber", "Lg23/a;", "migrationIdentifiers", "<init>", "(Ljava/lang/String;Ld23/e;Ld23/e;Ljava/lang/String;Ljava/lang/String;Lg23/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ld23/e;", PhoneLaunchActivity.TAG, "()Ld23/e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "Lg23/a;", "()Lg23/a;", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: h23.a$c, reason: from toString */
    public static final /* data */ class GoToSharedScreenWithContext implements InterfaceC31268a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String context;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC21203e screen;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final EnumC21203e fromScreen;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String email;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String phoneNumber;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final MigrationIdentifiers migrationIdentifiers;

        public GoToSharedScreenWithContext(String str, @NotNull EnumC21203e screen, EnumC21203e enumC21203e, String str2, String str3, MigrationIdentifiers migrationIdentifiers) {
            Intrinsics.checkNotNullParameter(screen, "screen");
            this.context = str;
            this.screen = screen;
            this.fromScreen = enumC21203e;
            this.email = str2;
            this.phoneNumber = str3;
            this.migrationIdentifiers = migrationIdentifiers;
        }

        /* renamed from: a, reason: from getter */
        public final String getContext() {
            return this.context;
        }

        /* renamed from: b, reason: from getter */
        public final String getEmail() {
            return this.email;
        }

        /* renamed from: c, reason: from getter */
        public final EnumC21203e getFromScreen() {
            return this.fromScreen;
        }

        /* renamed from: d, reason: from getter */
        public final MigrationIdentifiers getMigrationIdentifiers() {
            return this.migrationIdentifiers;
        }

        /* renamed from: e, reason: from getter */
        public final String getPhoneNumber() {
            return this.phoneNumber;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GoToSharedScreenWithContext)) {
                return false;
            }
            GoToSharedScreenWithContext goToSharedScreenWithContext = (GoToSharedScreenWithContext) other;
            return Intrinsics.m123810e(this.context, goToSharedScreenWithContext.context) && this.screen == goToSharedScreenWithContext.screen && this.fromScreen == goToSharedScreenWithContext.fromScreen && Intrinsics.m123810e(this.email, goToSharedScreenWithContext.email) && Intrinsics.m123810e(this.phoneNumber, goToSharedScreenWithContext.phoneNumber) && Intrinsics.m123810e(this.migrationIdentifiers, goToSharedScreenWithContext.migrationIdentifiers);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final EnumC21203e getScreen() {
            return this.screen;
        }

        public int hashCode() {
            String str = this.context;
            int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.screen.hashCode()) * 31;
            EnumC21203e enumC21203e = this.fromScreen;
            int iHashCode2 = (iHashCode + (enumC21203e == null ? 0 : enumC21203e.hashCode())) * 31;
            String str2 = this.email;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.phoneNumber;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            MigrationIdentifiers migrationIdentifiers = this.migrationIdentifiers;
            return iHashCode4 + (migrationIdentifiers != null ? migrationIdentifiers.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "GoToSharedScreenWithContext(context=" + this.context + ", screen=" + this.screen + ", fromScreen=" + this.fromScreen + ", email=" + this.email + ", phoneNumber=" + this.phoneNumber + ", migrationIdentifiers=" + this.migrationIdentifiers + ")";
        }

        public /* synthetic */ GoToSharedScreenWithContext(String str, EnumC21203e enumC21203e, EnumC21203e enumC21203e2, String str2, String str3, MigrationIdentifiers migrationIdentifiers, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, enumC21203e, (i14 & 4) != 0 ? null : enumC21203e2, (i14 & 8) != 0 ? null : str2, (i14 & 16) != 0 ? null : str3, (i14 & 32) != 0 ? null : migrationIdentifiers);
        }
    }

    /* compiled from: SharedUICallbackActions.kt */
    @Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001B\u0083\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0015R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\"\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b$\u0010\u0015R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\"\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b)\u0010.\u001a\u0004\b\u001e\u0010/R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001f\u001a\u0004\b0\u0010\u0015R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b0\u0010\u001f\u001a\u0004\b#\u0010\u0015R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001f\u001a\u0004\b!\u0010\u0015¨\u00061"}, m122960d2 = {"Lh23/a$b;", "Lh23/a;", "", "redirectContext", "loginScenarioType", "destinationUri", "", "Lo03/x8$b;", "userSessions", "Lt03/p;", Scopes.PROFILE, "Lt03/l;", "loyaltyMembershipInfo", "Lt03/a;", "authStepIdentifier", ULScreensKt.SCENARIO, "cmsToken", "authStepVariant", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lt03/p;Lt03/l;Lt03/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "h", "b", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Ljava/util/List;", "j", "()Ljava/util/List;", "Lt03/p;", "g", "()Lt03/p;", PhoneLaunchActivity.TAG, "Lt03/l;", "()Lt03/l;", "Lt03/a;", "()Lt03/a;", "i", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: h23.a$b, reason: from toString */
    public static final /* data */ class Completed implements InterfaceC31268a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String redirectContext;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String loginScenarioType;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String destinationUri;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final List<SessionAction.Session> userSessions;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final ULProfile profile;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final ULLoyaltyMembershipInfo loyaltyMembershipInfo;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final EnumC71299a authStepIdentifier;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final String scenario;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final String cmsToken;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        public final String authStepVariant;

        public Completed(String str, String str2, String str3, List<SessionAction.Session> list, ULProfile uLProfile, ULLoyaltyMembershipInfo uLLoyaltyMembershipInfo, EnumC71299a enumC71299a, String str4, String str5, String str6) {
            this.redirectContext = str;
            this.loginScenarioType = str2;
            this.destinationUri = str3;
            this.userSessions = list;
            this.profile = uLProfile;
            this.loyaltyMembershipInfo = uLLoyaltyMembershipInfo;
            this.authStepIdentifier = enumC71299a;
            this.scenario = str4;
            this.cmsToken = str5;
            this.authStepVariant = str6;
        }

        /* renamed from: a, reason: from getter */
        public final EnumC71299a getAuthStepIdentifier() {
            return this.authStepIdentifier;
        }

        /* renamed from: b, reason: from getter */
        public final String getAuthStepVariant() {
            return this.authStepVariant;
        }

        /* renamed from: c, reason: from getter */
        public final String getCmsToken() {
            return this.cmsToken;
        }

        /* renamed from: d, reason: from getter */
        public final String getDestinationUri() {
            return this.destinationUri;
        }

        /* renamed from: e, reason: from getter */
        public final String getLoginScenarioType() {
            return this.loginScenarioType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Completed)) {
                return false;
            }
            Completed completed = (Completed) other;
            return Intrinsics.m123810e(this.redirectContext, completed.redirectContext) && Intrinsics.m123810e(this.loginScenarioType, completed.loginScenarioType) && Intrinsics.m123810e(this.destinationUri, completed.destinationUri) && Intrinsics.m123810e(this.userSessions, completed.userSessions) && Intrinsics.m123810e(this.profile, completed.profile) && Intrinsics.m123810e(this.loyaltyMembershipInfo, completed.loyaltyMembershipInfo) && this.authStepIdentifier == completed.authStepIdentifier && Intrinsics.m123810e(this.scenario, completed.scenario) && Intrinsics.m123810e(this.cmsToken, completed.cmsToken) && Intrinsics.m123810e(this.authStepVariant, completed.authStepVariant);
        }

        /* renamed from: f, reason: from getter */
        public final ULLoyaltyMembershipInfo getLoyaltyMembershipInfo() {
            return this.loyaltyMembershipInfo;
        }

        /* renamed from: g, reason: from getter */
        public final ULProfile getProfile() {
            return this.profile;
        }

        /* renamed from: h, reason: from getter */
        public final String getRedirectContext() {
            return this.redirectContext;
        }

        public int hashCode() {
            String str = this.redirectContext;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.loginScenarioType;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.destinationUri;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            List<SessionAction.Session> list = this.userSessions;
            int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
            ULProfile uLProfile = this.profile;
            int iHashCode5 = (iHashCode4 + (uLProfile == null ? 0 : uLProfile.hashCode())) * 31;
            ULLoyaltyMembershipInfo uLLoyaltyMembershipInfo = this.loyaltyMembershipInfo;
            int iHashCode6 = (iHashCode5 + (uLLoyaltyMembershipInfo == null ? 0 : uLLoyaltyMembershipInfo.hashCode())) * 31;
            EnumC71299a enumC71299a = this.authStepIdentifier;
            int iHashCode7 = (iHashCode6 + (enumC71299a == null ? 0 : enumC71299a.hashCode())) * 31;
            String str4 = this.scenario;
            int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.cmsToken;
            int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.authStepVariant;
            return iHashCode9 + (str6 != null ? str6.hashCode() : 0);
        }

        /* renamed from: i, reason: from getter */
        public final String getScenario() {
            return this.scenario;
        }

        /* renamed from: j */
        public final List<SessionAction.Session> m93196j() {
            return this.userSessions;
        }

        @NotNull
        public String toString() {
            return "Completed(redirectContext=" + this.redirectContext + ", loginScenarioType=" + this.loginScenarioType + ", destinationUri=" + this.destinationUri + ", userSessions=" + this.userSessions + ", profile=" + this.profile + ", loyaltyMembershipInfo=" + this.loyaltyMembershipInfo + ", authStepIdentifier=" + this.authStepIdentifier + ", scenario=" + this.scenario + ", cmsToken=" + this.cmsToken + ", authStepVariant=" + this.authStepVariant + ")";
        }

        public /* synthetic */ Completed(String str, String str2, String str3, List list, ULProfile uLProfile, ULLoyaltyMembershipInfo uLLoyaltyMembershipInfo, EnumC71299a enumC71299a, String str4, String str5, String str6, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : list, (i14 & 16) != 0 ? null : uLProfile, (i14 & 32) != 0 ? null : uLLoyaltyMembershipInfo, (i14 & 64) != 0 ? null : enumC71299a, (i14 & 128) != 0 ? null : str4, (i14 & 256) != 0 ? null : str5, (i14 & 512) != 0 ? null : str6);
        }
    }
}
