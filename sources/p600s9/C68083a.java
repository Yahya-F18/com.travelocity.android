package p600s9;

import android.graphics.drawable.Drawable;
import coil.drawable.CrossfadeDrawable;
import coil.request.SuccessResult;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p283h9.EnumC31553d;
import p469o9.AbstractC57179j;
import p469o9.C57175f;
import p509p9.EnumC59715h;
import p600s9.InterfaceC68085c;

/* compiled from: CrossfadeTransition.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001:\u0001\rB-\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0014R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Ls9/a;", "Ls9/c;", "Ls9/d;", "target", "Lo9/j;", "result", "", "durationMillis", "", "preferExactIntrinsicSize", "<init>", "(Ls9/d;Lo9/j;IZ)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "Ls9/d;", "b", "Lo9/j;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "()I", "d", "Z", "()Z", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: s9.a */
/* loaded from: classes12.dex */
public final class C68083a implements InterfaceC68085c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC68086d target;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC57179j result;

    /* renamed from: c, reason: from kotlin metadata */
    public final int durationMillis;

    /* renamed from: d, reason: from kotlin metadata */
    public final boolean preferExactIntrinsicSize;

    /* compiled from: CrossfadeTransition.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Ls9/a$a;", "Ls9/c$a;", "", "durationMillis", "", "preferExactIntrinsicSize", "<init>", "(IZ)V", "Ls9/d;", "target", "Lo9/j;", "result", "Ls9/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ls9/d;Lo9/j;)Ls9/c;", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "getDurationMillis", "d", "Z", "getPreferExactIntrinsicSize", "()Z", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: s9.a$a */
    public static final class a implements InterfaceC68085c.a {

        /* renamed from: c, reason: from kotlin metadata */
        public final int durationMillis;

        /* renamed from: d, reason: from kotlin metadata */
        public final boolean preferExactIntrinsicSize;

        /* JADX WARN: Multi-variable type inference failed */
        @JvmOverloads
        public a() {
            this(0, 0 == true ? 1 : 0, 3, null);
        }

        @Override // p600s9.InterfaceC68085c.a
        @NotNull
        /* renamed from: a */
        public InterfaceC68085c mo213703a(@NotNull InterfaceC68086d target, @NotNull AbstractC57179j result) {
            return !(result instanceof SuccessResult) ? InterfaceC68085c.a.f272325b.mo213703a(target, result) : ((SuccessResult) result).getDataSource() == EnumC31553d.MEMORY_CACHE ? InterfaceC68085c.a.f272325b.mo213703a(target, result) : new C68083a(target, result, this.durationMillis, this.preferExactIntrinsicSize);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof a)) {
                return false;
            }
            a aVar = (a) other;
            return this.durationMillis == aVar.durationMillis && this.preferExactIntrinsicSize == aVar.preferExactIntrinsicSize;
        }

        public int hashCode() {
            return (this.durationMillis * 31) + Boolean.hashCode(this.preferExactIntrinsicSize);
        }

        @JvmOverloads
        public a(int i14, boolean z14) {
            this.durationMillis = i14;
            this.preferExactIntrinsicSize = z14;
            if (i14 <= 0) {
                throw new IllegalArgumentException("durationMillis must be > 0.");
            }
        }

        public /* synthetic */ a(int i14, boolean z14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
            this((i15 & 1) != 0 ? 100 : i14, (i15 & 2) != 0 ? false : z14);
        }
    }

    @JvmOverloads
    public C68083a(@NotNull InterfaceC68086d interfaceC68086d, @NotNull AbstractC57179j abstractC57179j, int i14, boolean z14) {
        this.target = interfaceC68086d;
        this.result = abstractC57179j;
        this.durationMillis = i14;
        this.preferExactIntrinsicSize = z14;
        if (i14 <= 0) {
            throw new IllegalArgumentException("durationMillis must be > 0.");
        }
    }

    @Override // p600s9.InterfaceC68085c
    /* renamed from: a */
    public void mo213700a() {
        Drawable drawableMo34563d = this.target.mo34563d();
        Drawable drawable = this.result.getDrawable();
        EnumC59715h scale = this.result.getCom.expedia.cars.utils.ReqResponseLog.KEY_REQUEST java.lang.String().getScale();
        int i14 = this.durationMillis;
        AbstractC57179j abstractC57179j = this.result;
        CrossfadeDrawable crossfadeDrawable = new CrossfadeDrawable(drawableMo34563d, drawable, scale, i14, ((abstractC57179j instanceof SuccessResult) && ((SuccessResult) abstractC57179j).getIsPlaceholderCached()) ? false : true, this.preferExactIntrinsicSize);
        AbstractC57179j abstractC57179j2 = this.result;
        if (abstractC57179j2 instanceof SuccessResult) {
            this.target.mo34550a(crossfadeDrawable);
        } else if (abstractC57179j2 instanceof C57175f) {
            this.target.mo34552c(crossfadeDrawable);
        }
    }

    /* renamed from: b, reason: from getter */
    public final int getDurationMillis() {
        return this.durationMillis;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getPreferExactIntrinsicSize() {
        return this.preferExactIntrinsicSize;
    }
}
