package p722x;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p687w.C78644e;
import p687w.C78645f;
import p687w.InterfaceC78643d;

/* compiled from: ReceiveContentConfiguration.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0010\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\b¨\u0006\u0011"}, m122960d2 = {"Lx/b;", "Lx/c;", "Lw/e;", "receiveContentNode", "<init>", "(Lw/e;)V", "Lw/d;", "d", "()Lw/d;", "b", "Lw/e;", "e", "()Lw/e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lw/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "receiveContentListener", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: x.b */
/* loaded from: classes.dex */
public final class C81219b extends AbstractC81220c {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C78644e receiveContentNode;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC78643d receiveContentListener = new a();

    /* compiled from: ReceiveContentConfiguration.kt */
    @Metadata(m122959d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0004J\u0019\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u000e\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\r¨\u0006\u000f"}, m122960d2 = {"x/b$a", "Lw/d;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", "d", "b", "e", "Lw/f;", "transferableContent", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lw/f;)Lw/f;", "", "I", "nodeEnterCount", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: x.b$a */
    public static final class a implements InterfaceC78643d {

        /* renamed from: a, reason: from kotlin metadata */
        public int nodeEnterCount;

        public a() {
        }

        @Override // p687w.InterfaceC78643d
        /* renamed from: a */
        public C78645f mo106038a(@NotNull C78645f transferableContent) {
            C78645f c78645fMo106038a = C81219b.this.getReceiveContentNode().getReceiveContentListener().mo106038a(transferableContent);
            if (c78645fMo106038a == null) {
                return null;
            }
            InterfaceC78643d interfaceC78643dM256778d = C81219b.this.m256778d();
            return interfaceC78643dM256778d == null ? c78645fMo106038a : interfaceC78643dM256778d.mo106038a(c78645fMo106038a);
        }

        @Override // p687w.InterfaceC78643d
        /* renamed from: b */
        public void mo246972b() {
            int i14 = this.nodeEnterCount + 1;
            this.nodeEnterCount = i14;
            if (i14 == 1) {
                C81219b.this.getReceiveContentNode().getReceiveContentListener().mo246972b();
            }
            InterfaceC78643d interfaceC78643dM256778d = C81219b.this.m256778d();
            if (interfaceC78643dM256778d != null) {
                interfaceC78643dM256778d.mo246972b();
            }
        }

        @Override // p687w.InterfaceC78643d
        /* renamed from: c */
        public void mo246973c() {
            this.nodeEnterCount = 0;
            C81219b.this.getReceiveContentNode().getReceiveContentListener().mo246973c();
        }

        @Override // p687w.InterfaceC78643d
        /* renamed from: d */
        public void mo246974d() {
            C81219b.this.getReceiveContentNode().getReceiveContentListener().mo246974d();
            this.nodeEnterCount = 0;
        }

        @Override // p687w.InterfaceC78643d
        /* renamed from: e */
        public void mo246975e() {
            int i14 = this.nodeEnterCount;
            int iM123969g = C41123b.m123969g(i14 - 1, 0);
            this.nodeEnterCount = iM123969g;
            if (iM123969g == 0 && i14 > 0) {
                C81219b.this.getReceiveContentNode().getReceiveContentListener().mo246975e();
            }
            InterfaceC78643d interfaceC78643dM256778d = C81219b.this.m256778d();
            if (interfaceC78643dM256778d != null) {
                interfaceC78643dM256778d.mo246975e();
            }
        }
    }

    public C81219b(@NotNull C78644e c78644e) {
        this.receiveContentNode = c78644e;
    }

    @Override // p722x.AbstractC81220c
    @NotNull
    /* renamed from: a, reason: from getter */
    public InterfaceC78643d getReceiveContentListener() {
        return this.receiveContentListener;
    }

    /* renamed from: d */
    public final InterfaceC78643d m256778d() {
        AbstractC81220c abstractC81220cM256782b = C81221d.m256782b(this.receiveContentNode);
        if (abstractC81220cM256782b != null) {
            return abstractC81220cM256782b.getReceiveContentListener();
        }
        return null;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final C78644e getReceiveContentNode() {
        return this.receiveContentNode;
    }
}
