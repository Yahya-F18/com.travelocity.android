package p724x1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42773v;
import p396l2.C42774w;

/* compiled from: Placeholder.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0004\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016R\u001d\u0010\u0006\u001a\u00020\u00058\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0015\u0010\u0018\u001a\u0004\b\u0017\u0010\u000f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0019"}, m122960d2 = {"Lx1/x;", "", "Ll2/v;", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "Lx1/y;", "placeholderVerticalAlign", "<init>", "(JJILkotlin/jvm/internal/DefaultConstructorMarker;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()J", "b", "I", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: x1.x, reason: from toString */
/* loaded from: classes.dex */
public final class Placeholder {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final long width;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final long height;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int placeholderVerticalAlign;

    public /* synthetic */ Placeholder(long j14, long j15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14, j15, i14);
    }

    /* renamed from: a, reason: from getter */
    public final long getHeight() {
        return this.height;
    }

    /* renamed from: b, reason: from getter */
    public final int getPlaceholderVerticalAlign() {
        return this.placeholderVerticalAlign;
    }

    /* renamed from: c, reason: from getter */
    public final long getWidth() {
        return this.width;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Placeholder)) {
            return false;
        }
        Placeholder placeholder = (Placeholder) other;
        return C42773v.m134863e(this.width, placeholder.width) && C42773v.m134863e(this.height, placeholder.height) && C81442y.m257857i(this.placeholderVerticalAlign, placeholder.placeholderVerticalAlign);
    }

    public int hashCode() {
        return (((C42773v.m134867i(this.width) * 31) + C42773v.m134867i(this.height)) * 31) + C81442y.m257858j(this.placeholderVerticalAlign);
    }

    @NotNull
    public String toString() {
        return "Placeholder(width=" + ((Object) C42773v.m134868j(this.width)) + ", height=" + ((Object) C42773v.m134868j(this.height)) + ", placeholderVerticalAlign=" + ((Object) C81442y.m257859k(this.placeholderVerticalAlign)) + ')';
    }

    public Placeholder(long j14, long j15, int i14) {
        this.width = j14;
        this.height = j15;
        this.placeholderVerticalAlign = i14;
        if (C42774w.m134877g(j14)) {
            throw new IllegalArgumentException("width cannot be TextUnit.Unspecified");
        }
        if (C42774w.m134877g(j15)) {
            throw new IllegalArgumentException("height cannot be TextUnit.Unspecified");
        }
    }
}
