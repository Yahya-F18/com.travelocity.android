package p340j9;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p283h9.AbstractC31567r;
import p283h9.EnumC31553d;

/* compiled from: FetchResult.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0019\u001a\u0004\b\u0012\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lj9/l;", "Lj9/g;", "Lh9/r;", "source", "", "mimeType", "Lh9/d;", "dataSource", "<init>", "(Lh9/r;Ljava/lang/String;Lh9/d;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lh9/r;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lh9/r;", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "Lh9/d;", "()Lh9/d;", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: j9.l */
/* loaded from: classes12.dex */
public final class C36281l extends AbstractC36276g {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC31567r source;

    /* renamed from: b, reason: from kotlin metadata */
    public final String mimeType;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final EnumC31553d dataSource;

    public C36281l(@NotNull AbstractC31567r abstractC31567r, String str, @NotNull EnumC31553d enumC31553d) {
        super(null);
        this.source = abstractC31567r;
        this.mimeType = str;
        this.dataSource = enumC31553d;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EnumC31553d getDataSource() {
        return this.dataSource;
    }

    /* renamed from: b, reason: from getter */
    public final String getMimeType() {
        return this.mimeType;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final AbstractC31567r getSource() {
        return this.source;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C36281l)) {
            return false;
        }
        C36281l c36281l = (C36281l) other;
        return Intrinsics.m123810e(this.source, c36281l.source) && Intrinsics.m123810e(this.mimeType, c36281l.mimeType) && this.dataSource == c36281l.dataSource;
    }

    public int hashCode() {
        int iHashCode = this.source.hashCode() * 31;
        String str = this.mimeType;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.dataSource.hashCode();
    }
}
