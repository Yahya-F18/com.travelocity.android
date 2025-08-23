package ps1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AttachmentData.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\rR\u0014\u0010\u001b\u001a\u00020\u00188&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a\u0082\u0001\u0002\u001c\u001d¨\u0006\u001e"}, m122960d2 = {"Lps1/a;", "", "<init>", "()V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/UUID;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/UUID;", "attachmentId", "Lps1/c;", "d", "()Lps1/c;", "status", "b", "fileName", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()J", "fileSize", "Lps1/d;", "Lps1/e;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ps1.a */
/* loaded from: classes18.dex */
public abstract class AbstractC60917a {
    public /* synthetic */ AbstractC60917a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    /* renamed from: a */
    public abstract UUID mo190286a();

    @NotNull
    /* renamed from: b */
    public abstract String mo190287b();

    /* renamed from: c */
    public abstract long mo190288c();

    /* renamed from: d */
    public abstract EnumC60919c mo190289d();

    public boolean equals(Object other) {
        if (!(other instanceof AbstractC60917a)) {
            return false;
        }
        AbstractC60917a abstractC60917a = (AbstractC60917a) other;
        return Intrinsics.m123810e(mo190286a(), abstractC60917a.mo190286a()) && mo190289d() == abstractC60917a.mo190289d();
    }

    public int hashCode() {
        return mo190286a().hashCode();
    }

    @NotNull
    public String toString() {
        return "fileName='" + mo190287b() + "', status=" + mo190289d() + ", fileSize=" + mo190288c() + ", attachmentId=" + mo190286a();
    }

    public AbstractC60917a() {
    }
}
