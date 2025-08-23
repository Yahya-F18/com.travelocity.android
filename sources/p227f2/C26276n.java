package p227f2;

import androidx.emoji2.text.C3948c;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EmojiCompatStatus.android.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0007¨\u0006\f"}, m122960d2 = {"Lf2/n;", "Lf2/q;", "<init>", "()V", "Ln0/d3;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ln0/d3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/d3;", "loadState", "fontLoaded", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: f2.n */
/* loaded from: classes.dex */
public final class C26276n implements InterfaceC26279q {

    /* renamed from: a, reason: from kotlin metadata */
    public InterfaceC53426d3<Boolean> loadState;

    /* compiled from: EmojiCompatStatus.android.kt */
    @Metadata(m122959d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"f2/n$a", "Landroidx/emoji2/text/c$f;", "", "b", "()V", "", "throwable", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Throwable;)V", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: f2.n$a */
    public static final class a extends C3948c.f {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f95297a;

        /* renamed from: b */
        public final /* synthetic */ C26276n f95298b;

        public a(InterfaceC53449i1<Boolean> interfaceC53449i1, C26276n c26276n) {
            this.f95297a = interfaceC53449i1;
            this.f95298b = c26276n;
        }

        @Override // androidx.emoji2.text.C3948c.f
        /* renamed from: a */
        public void mo5576a(Throwable throwable) {
            this.f95298b.loadState = C26280r.f95303a;
        }

        @Override // androidx.emoji2.text.C3948c.f
        /* renamed from: b */
        public void mo5577b() {
            this.f95297a.setValue(Boolean.TRUE);
            this.f95298b.loadState = new C26281s(true);
        }
    }

    public C26276n() {
        this.loadState = C3948c.m17958k() ? m78018c() : null;
    }

    @Override // p227f2.InterfaceC26279q
    @NotNull
    /* renamed from: a */
    public InterfaceC53426d3<Boolean> mo78017a() {
        InterfaceC53426d3<Boolean> interfaceC53426d3 = this.loadState;
        if (interfaceC53426d3 != null) {
            Intrinsics.m123812g(interfaceC53426d3);
            return interfaceC53426d3;
        }
        if (!C3948c.m17958k()) {
            return C26280r.f95303a;
        }
        InterfaceC53426d3<Boolean> interfaceC53426d3M78018c = m78018c();
        this.loadState = interfaceC53426d3M78018c;
        Intrinsics.m123812g(interfaceC53426d3M78018c);
        return interfaceC53426d3M78018c;
    }

    /* renamed from: c */
    public final InterfaceC53426d3<Boolean> m78018c() {
        C3948c c3948cM17954c = C3948c.m17954c();
        if (c3948cM17954c.m17962g() == 1) {
            return new C26281s(true);
        }
        InterfaceC53449i1 interfaceC53449i1M167685f = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
        c3948cM17954c.m17973v(new a(interfaceC53449i1M167685f, this));
        return interfaceC53449i1M167685f;
    }
}
