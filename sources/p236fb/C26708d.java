package p236fb;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46484l0;
import na.HttpHeader;
import org.jetbrains.annotations.NotNull;

/* compiled from: HttpExecutionContext.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00142\u00020\u0001:\u0001\u001dB/\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0018\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, m122960d2 = {"Lfb/d;", "Lma/l0$b;", "", "startMillis", "endMillis", "", "statusCode", "", "Lna/f;", "headers", "<init>", "(JJILjava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "J", "getStartMillis", "()J", "d", "getEndMillis", "e", "I", "g", "()I", PhoneLaunchActivity.TAG, "Ljava/util/List;", "()Ljava/util/List;", "Lma/l0$c;", "getKey", "()Lma/l0$c;", Element.JSON_PROPERTY_KEY, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fb.d */
/* loaded from: classes12.dex */
public final class C26708d implements InterfaceC46484l0.b {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c, reason: from kotlin metadata */
    public final long startMillis;

    /* renamed from: d, reason: from kotlin metadata */
    public final long endMillis;

    /* renamed from: e, reason: from kotlin metadata */
    public final int statusCode;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final List<HttpHeader> headers;

    /* compiled from: HttpExecutionContext.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lfb/d$a;", "Lma/l0$c;", "Lfb/d;", "<init>", "()V", "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fb.d$a, reason: from kotlin metadata */
    public static final class Companion implements InterfaceC46484l0.c<C26708d> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }

    @Deprecated
    public C26708d(long j14, long j15, int i14, @NotNull List<HttpHeader> headers) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.startMillis = j14;
        this.endMillis = j15;
        this.statusCode = i14;
        this.headers = headers;
    }

    @NotNull
    /* renamed from: f */
    public final List<HttpHeader> m79205f() {
        return this.headers;
    }

    /* renamed from: g, reason: from getter */
    public final int getStatusCode() {
        return this.statusCode;
    }

    @Override // ma.InterfaceC46484l0.b
    @NotNull
    public InterfaceC46484l0.c<?> getKey() {
        return INSTANCE;
    }
}
