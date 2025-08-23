package d23;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import g23.MigrationIdentifiers;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import o03.IdentitySuccessResponse;
import org.jetbrains.annotations.NotNull;
import x03.EnumC81293f3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SharedUIProvider.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b'\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B]\b\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0014\u0010\u0015R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u0011R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0017\u001a\u0004\b\"\u0010\u0019\"\u0004\b#\u0010\u0011R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0017\u001a\u0004\b%\u0010\u0019\"\u0004\b&\u0010\u0011R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\u0017\u001a\u0004\b(\u0010\u0019\"\u0004\b)\u0010\u0011R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010\u0013R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u0010\u0015j\u0002\b3j\u0002\b+j\u0002\b(j\u0002\b4j\u0002\b5j\u0002\b0j\u0002\b\u001dj\u0002\b#j\u0002\b)¨\u00066"}, m122960d2 = {"Ld23/e;", "", "", "context", "Lx03/f3;", "pageLocation", "email", "phoneNumber", "loginScenarioType", "Lo03/e6$c;", "flowContext", "Lg23/a;", "migrationIdentifiers", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lx03/f3;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lo03/e6$c;Lg23/a;)V", "", "w", "(Ljava/lang/String;)V", "x", "(Lo03/e6$c;)V", "y", "(Lg23/a;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "setContext", "e", "Lx03/f3;", "q", "()Lx03/f3;", "u", "(Lx03/f3;)V", PhoneLaunchActivity.TAG, "i", "r", "g", "getPhoneNumber", Defaults.ABLY_VERSION_PARAM, "h", "m", "s", "Lo03/e6$c;", "l", "()Lo03/e6$c;", "setFlowContext", "j", "Lg23/a;", "p", "()Lg23/a;", "t", "k", "n", "o", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: d23.e */
/* loaded from: classes3.dex */
public final class EnumC21203e {

    /* renamed from: k */
    public static final EnumC21203e f73078k = new EnumC21203e("INPUT_PHONE_NUMBER", 0, null, null, null, null, null, null, null, 127, null);

    /* renamed from: l */
    public static final EnumC21203e f73079l = new EnumC21203e("VERIFY_OTP", 1, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, null, 127, null);

    /* renamed from: m */
    public static final EnumC21203e f73080m = new EnumC21203e("CONFIRM_NUMBER", 2, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, null, 127, null);

    /* renamed from: n */
    public static final EnumC21203e f73081n = new EnumC21203e("CONFIRM_EMAIL", 3, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, null, 127, null);

    /* renamed from: o */
    public static final EnumC21203e f73082o = new EnumC21203e("SEND_CODE", 4, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, null, 127, null);

    /* renamed from: p */
    public static final EnumC21203e f73083p = new EnumC21203e("ENTER_PASSWORD", 5, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, null, 127, null);

    /* renamed from: q */
    public static final EnumC21203e f73084q = new EnumC21203e("MERGE_SCREEN", 6, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, null, 127, null);

    /* renamed from: r */
    public static final EnumC21203e f73085r = new EnumC21203e("USER_DETAILS", 7, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, null, 127, null);

    /* renamed from: s */
    public static final EnumC21203e f73086s = new EnumC21203e(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 8, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, null, 127, null);

    /* renamed from: t */
    public static final /* synthetic */ EnumC21203e[] f73087t;

    /* renamed from: u */
    public static final /* synthetic */ EnumEntries f73088u;

    /* renamed from: d, reason: from kotlin metadata */
    public String context;

    /* renamed from: e, reason: from kotlin metadata */
    public EnumC81293f3 pageLocation;

    /* renamed from: f, reason: from kotlin metadata */
    public String email;

    /* renamed from: g, reason: from kotlin metadata */
    public String phoneNumber;

    /* renamed from: h, reason: from kotlin metadata */
    public String loginScenarioType;

    /* renamed from: i, reason: from kotlin metadata */
    public IdentitySuccessResponse.FlowContext flowContext;

    /* renamed from: j, reason: from kotlin metadata */
    public MigrationIdentifiers migrationIdentifiers;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        EnumC21203e[] enumC21203eArrM62297a = m62297a();
        f73087t = enumC21203eArrM62297a;
        f73088u = EnumEntriesKt.m123683a(enumC21203eArrM62297a);
    }

    public EnumC21203e(String str, int i14, String str2, EnumC81293f3 enumC81293f3, String str3, String str4, String str5, IdentitySuccessResponse.FlowContext flowContext, MigrationIdentifiers migrationIdentifiers) {
        this.context = str2;
        this.pageLocation = enumC81293f3;
        this.email = str3;
        this.phoneNumber = str4;
        this.loginScenarioType = str5;
        this.flowContext = flowContext;
        this.migrationIdentifiers = migrationIdentifiers;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC21203e[] m62297a() {
        return new EnumC21203e[]{f73078k, f73079l, f73080m, f73081n, f73082o, f73083p, f73084q, f73085r, f73086s};
    }

    public static EnumC21203e valueOf(String str) {
        return (EnumC21203e) Enum.valueOf(EnumC21203e.class, str);
    }

    public static EnumC21203e[] values() {
        return (EnumC21203e[]) f73087t.clone();
    }

    /* renamed from: b, reason: from getter */
    public final String getContext() {
        return this.context;
    }

    /* renamed from: i, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* renamed from: l, reason: from getter */
    public final IdentitySuccessResponse.FlowContext getFlowContext() {
        return this.flowContext;
    }

    /* renamed from: m, reason: from getter */
    public final String getLoginScenarioType() {
        return this.loginScenarioType;
    }

    /* renamed from: p, reason: from getter */
    public final MigrationIdentifiers getMigrationIdentifiers() {
        return this.migrationIdentifiers;
    }

    /* renamed from: q, reason: from getter */
    public final EnumC81293f3 getPageLocation() {
        return this.pageLocation;
    }

    /* renamed from: r */
    public final void m62304r(String str) {
        this.email = str;
    }

    /* renamed from: s */
    public final void m62305s(String str) {
        this.loginScenarioType = str;
    }

    /* renamed from: t */
    public final void m62306t(MigrationIdentifiers migrationIdentifiers) {
        this.migrationIdentifiers = migrationIdentifiers;
    }

    /* renamed from: u */
    public final void m62307u(EnumC81293f3 enumC81293f3) {
        this.pageLocation = enumC81293f3;
    }

    /* renamed from: v */
    public final void m62308v(String str) {
        this.phoneNumber = str;
    }

    /* renamed from: w */
    public final void m62309w(String context) {
        this.context = context;
    }

    /* renamed from: x */
    public final void m62310x(IdentitySuccessResponse.FlowContext flowContext) {
        this.flowContext = flowContext;
    }

    /* renamed from: y */
    public final void m62311y(@NotNull MigrationIdentifiers migrationIdentifiers) {
        Intrinsics.checkNotNullParameter(migrationIdentifiers, "migrationIdentifiers");
        this.migrationIdentifiers = migrationIdentifiers;
    }

    public /* synthetic */ EnumC21203e(String str, int i14, String str2, EnumC81293f3 enumC81293f3, String str3, String str4, String str5, IdentitySuccessResponse.FlowContext flowContext, MigrationIdentifiers migrationIdentifiers, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i14, (i15 & 1) != 0 ? null : str2, (i15 & 2) != 0 ? null : enumC81293f3, (i15 & 4) != 0 ? null : str3, (i15 & 8) != 0 ? null : str4, (i15 & 16) != 0 ? null : str5, (i15 & 32) != 0 ? null : flowContext, (i15 & 64) != 0 ? null : migrationIdentifiers);
    }
}
