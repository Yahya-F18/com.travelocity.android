package n03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import t03.ULUserSession;

/* compiled from: NetworkingEvents.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Ln03/c;", "Ln03/b;", "Lt03/w;", "session", "<init>", "(Lt03/w;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lt03/w;", "()Lt03/w;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: n03.c */
/* loaded from: classes3.dex */
public final class C53529c implements InterfaceC53528b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ULUserSession session;

    public C53529c(@NotNull ULUserSession session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.session = session;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ULUserSession getSession() {
        return this.session;
    }
}
