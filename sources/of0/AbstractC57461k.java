package of0;

import bf0.InterfaceC6448a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: UploadStatus.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000  2\u00020\u0001:\f\u001e\u001c# &\u0012\u0019\u0016()*+B)\b\u0004\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ9\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ;\u0010\u001c\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b#\u0010%\u001a\u0004\b&\u0010'\u0082\u0001\u000b,-./0123456¨\u00067"}, m122960d2 = {"Lof0/k;", "", "", "shouldRetry", "", UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, "", "throwable", "<init>", "(ZILjava/lang/Throwable;)V", "", "context", "byteSize", "Lbf0/a;", "logger", "attempts", "requestId", "", PhoneLaunchActivity.TAG, "(Ljava/lang/String;ILbf0/a;ILjava/lang/String;)V", "", "Lbf0/a$d;", "h", "()Ljava/util/List;", "Lbf0/a$c;", "g", "()Lbf0/a$c;", "requestAttempts", "b", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/Throwable;I)Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "d", "()Z", "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()I", "Ljava/lang/Throwable;", "e", "()Ljava/lang/Throwable;", "i", "j", "k", "l", "Lof0/k$b;", "Lof0/k$c;", "Lof0/k$d;", "Lof0/k$e;", "Lof0/k$f;", "Lof0/k$g;", "Lof0/k$h;", "Lof0/k$i;", "Lof0/k$j;", "Lof0/k$k;", "Lof0/k$l;", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: of0.k */
/* loaded from: classes17.dex */
public abstract class AbstractC57461k {

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean shouldRetry;

    /* renamed from: b, reason: from kotlin metadata */
    public final int code;

    /* renamed from: c, reason: from kotlin metadata */
    public final Throwable throwable;

    /* compiled from: UploadStatus.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lof0/k$b;", "Lof0/k;", "", "throwable", "<init>", "(Ljava/lang/Throwable;)V", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: of0.k$b */
    public static final class b extends AbstractC57461k {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull Throwable throwable) {
            super(true, 0, throwable, 2, null);
            Intrinsics.checkNotNullParameter(throwable, "throwable");
        }
    }

    /* compiled from: UploadStatus.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lof0/k$c;", "Lof0/k;", "", "responseCode", "<init>", "(I)V", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: of0.k$c */
    public static final class c extends AbstractC57461k {
        public c(int i14) {
            super(false, i14, null, 4, null);
        }
    }

    /* compiled from: UploadStatus.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lof0/k$d;", "Lof0/k;", "", "responseCode", "<init>", "(I)V", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: of0.k$d */
    public static final class d extends AbstractC57461k {
        public d(int i14) {
            super(true, i14, null, 4, null);
        }
    }

    /* compiled from: UploadStatus.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lof0/k$e;", "Lof0/k;", "", "responseCode", "<init>", "(I)V", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: of0.k$e */
    public static final class e extends AbstractC57461k {
        public e(int i14) {
            super(true, i14, null, 4, null);
        }
    }

    /* compiled from: UploadStatus.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lof0/k$f;", "Lof0/k;", "", "responseCode", "<init>", "(I)V", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: of0.k$f */
    public static final class f extends AbstractC57461k {
        public f(int i14) {
            super(false, i14, null, 4, null);
        }
    }

    /* compiled from: UploadStatus.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lof0/k$g;", "Lof0/k;", "", "throwable", "<init>", "(Ljava/lang/Throwable;)V", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: of0.k$g */
    public static final class g extends AbstractC57461k {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(@NotNull Throwable throwable) {
            super(true, 0, throwable, 2, null);
            Intrinsics.checkNotNullParameter(throwable, "throwable");
        }
    }

    /* compiled from: UploadStatus.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lof0/k$h;", "Lof0/k;", "", "throwable", "<init>", "(Ljava/lang/Throwable;)V", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: of0.k$h */
    public static final class h extends AbstractC57461k {
        public h(Throwable th4) {
            super(false, 0, th4, 2, null);
        }
    }

    /* compiled from: UploadStatus.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lof0/k$i;", "Lof0/k;", "", "responseCode", "<init>", "(I)V", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: of0.k$i */
    public static final class i extends AbstractC57461k {
        public i(int i14) {
            super(false, i14, null, 4, null);
        }
    }

    /* compiled from: UploadStatus.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lof0/k$j;", "Lof0/k;", "", "throwable", "<init>", "(Ljava/lang/Throwable;)V", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: of0.k$j */
    public static final class j extends AbstractC57461k {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(@NotNull Throwable throwable) {
            super(true, 0, throwable, 2, null);
            Intrinsics.checkNotNullParameter(throwable, "throwable");
        }
    }

    /* compiled from: UploadStatus.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lof0/k$k;", "Lof0/k;", "", "responseCode", "<init>", "(I)V", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: of0.k$k */
    public static final class k extends AbstractC57461k {
        public k(int i14) {
            super(false, i14, null, 4, null);
        }
    }

    /* compiled from: UploadStatus.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lof0/k$l;", "Lof0/k;", "<init>", "()V", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: of0.k$l */
    public static final class l extends AbstractC57461k {

        /* renamed from: e */
        @NotNull
        public static final l f228346e = new l();

        public l() {
            super(false, 0, null, 4, null);
        }
    }

    /* compiled from: UploadStatus.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: of0.k$m */
    public static final class m extends Lambda implements Function0<String> {

        /* renamed from: e */
        public final /* synthetic */ String f228348e;

        /* renamed from: f */
        public final /* synthetic */ int f228349f;

        /* renamed from: g */
        public final /* synthetic */ String f228350g;

        /* renamed from: h */
        public final /* synthetic */ int f228351h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(String str, int i14, String str2, int i15) {
            super(0);
            this.f228348e = str;
            this.f228349f = i14;
            this.f228350g = str2;
            this.f228351h = i15;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            AbstractC57461k abstractC57461k = AbstractC57461k.this;
            return abstractC57461k.m179492b(this.f228348e, this.f228349f, this.f228350g, abstractC57461k.getThrowable(), this.f228351h);
        }
    }

    public /* synthetic */ AbstractC57461k(boolean z14, int i14, Throwable th4, DefaultConstructorMarker defaultConstructorMarker) {
        this(z14, i14, th4);
    }

    /* renamed from: b */
    public final String m179492b(String requestId, int byteSize, String context, Throwable throwable, int requestAttempts) {
        StringBuilder sb4 = new StringBuilder();
        if (requestId == null) {
            sb4.append("Batch [" + byteSize + " bytes] (" + context + ")");
        } else {
            sb4.append("Batch " + requestId + " [" + byteSize + " bytes] (" + context + ")");
        }
        if (this instanceof b) {
            sb4.append(" failed because of a DNS error");
        } else if (this instanceof c) {
            sb4.append(" failed because of a processing error or invalid data");
        } else if (this instanceof d) {
            sb4.append(" failed because of an intake rate limitation");
        } else if (this instanceof e) {
            sb4.append(" failed because of a server processing error");
        } else if (this instanceof f) {
            sb4.append(" failed because your token is invalid");
        } else if (this instanceof g) {
            sb4.append(" failed because of a network error");
        } else if (this instanceof h) {
            sb4.append(" failed because of an error when creating the request");
        } else if (this instanceof j) {
            sb4.append(" failed because of an unknown error");
        } else if (this instanceof k) {
            sb4.append(" failed because of an unexpected HTTP error (status code = " + this.code + ")");
        } else if (this instanceof l) {
            sb4.append(" status is unknown");
        } else if (this instanceof i) {
            sb4.append(" sent successfully.");
        }
        if (throwable != null) {
            sb4.append(" (");
            sb4.append(throwable.getClass().getName());
            sb4.append(": ");
            sb4.append(throwable.getMessage());
            sb4.append(")");
        }
        if (this.shouldRetry) {
            sb4.append("; we will retry later.");
        } else if (!(this instanceof i)) {
            sb4.append("; the batch was dropped.");
        }
        if (this instanceof f) {
            sb4.append(" Make sure that the provided token still exists and you're targeting the relevant Datadog site.");
        }
        String str = String.format(Locale.US, " This request was attempted %d time(s).", Arrays.copyOf(new Object[]{Integer.valueOf(requestAttempts), Integer.valueOf(this.code)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        sb4.append(str);
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: c, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getShouldRetry() {
        return this.shouldRetry;
    }

    /* renamed from: e, reason: from getter */
    public final Throwable getThrowable() {
        return this.throwable;
    }

    /* renamed from: f */
    public final void m179496f(@NotNull String context, int byteSize, @NotNull InterfaceC6448a logger, int attempts, String requestId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(logger, "logger");
        InterfaceC6448a.b.m28026b(logger, m179497g(), m179498h(), new m(requestId, byteSize, context, attempts), null, false, null, 56, null);
    }

    /* renamed from: g */
    public final InterfaceC6448a.c m179497g() {
        if (this instanceof c ? true : this instanceof e ? true : this instanceof f ? true : this instanceof h ? true : this instanceof j ? true : this instanceof k) {
            return InterfaceC6448a.c.ERROR;
        }
        if (this instanceof b ? true : this instanceof d ? true : this instanceof l ? true : this instanceof g) {
            return InterfaceC6448a.c.WARN;
        }
        if (this instanceof i) {
            return InterfaceC6448a.c.INFO;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: h */
    public final List<InterfaceC6448a.d> m179498h() {
        if (this instanceof c ? true : this instanceof d ? true : this instanceof l) {
            return C41063f.m123530q(InterfaceC6448a.d.USER, InterfaceC6448a.d.TELEMETRY);
        }
        if (this instanceof b ? true : this instanceof e ? true : this instanceof f ? true : this instanceof g ? true : this instanceof h ? true : this instanceof i ? true : this instanceof j ? true : this instanceof k) {
            return C41062e.m123518e(InterfaceC6448a.d.USER);
        }
        throw new NoWhenBranchMatchedException();
    }

    public AbstractC57461k(boolean z14, int i14, Throwable th4) {
        this.shouldRetry = z14;
        this.code = i14;
        this.throwable = th4;
    }

    public /* synthetic */ AbstractC57461k(boolean z14, int i14, Throwable th4, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? false : z14, (i15 & 2) != 0 ? 0 : i14, (i15 & 4) != 0 ? null : th4, null);
    }
}
