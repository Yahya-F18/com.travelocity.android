package p600s9;

import coil.request.SuccessResult;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p469o9.AbstractC57179j;
import p469o9.C57175f;
import p600s9.InterfaceC68085c;

/* compiled from: NoneTransition.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Ls9/b;", "Ls9/c;", "Ls9/d;", "target", "Lo9/j;", "result", "<init>", "(Ls9/d;Lo9/j;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "Ls9/d;", "b", "Lo9/j;", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: s9.b */
/* loaded from: classes12.dex */
public final class C68084b implements InterfaceC68085c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC68086d target;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC57179j result;

    /* compiled from: NoneTransition.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Ls9/b$a;", "Ls9/c$a;", "<init>", "()V", "Ls9/d;", "target", "Lo9/j;", "result", "Ls9/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ls9/d;Lo9/j;)Ls9/c;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: s9.b$a */
    public static final class a implements InterfaceC68085c.a {
        @Override // p600s9.InterfaceC68085c.a
        @NotNull
        /* renamed from: a */
        public InterfaceC68085c mo213703a(@NotNull InterfaceC68086d target, @NotNull AbstractC57179j result) {
            return new C68084b(target, result);
        }

        public boolean equals(Object other) {
            return other instanceof a;
        }

        public int hashCode() {
            return a.class.hashCode();
        }
    }

    public C68084b(@NotNull InterfaceC68086d interfaceC68086d, @NotNull AbstractC57179j abstractC57179j) {
        this.target = interfaceC68086d;
        this.result = abstractC57179j;
    }

    @Override // p600s9.InterfaceC68085c
    /* renamed from: a */
    public void mo213700a() {
        AbstractC57179j abstractC57179j = this.result;
        if (abstractC57179j instanceof SuccessResult) {
            this.target.mo34550a(((SuccessResult) abstractC57179j).getDrawable());
        } else if (abstractC57179j instanceof C57175f) {
            this.target.mo34552c(abstractC57179j.getDrawable());
        }
    }
}
