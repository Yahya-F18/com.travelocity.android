package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p033b2.C5869b;
import p227f2.C26282t;
import p227f2.C26283u;

/* compiled from: FontFamilyResolver.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u001e\u0010\t\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0012\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Lc2/v0;", "", "<init>", "()V", "Lc2/u0;", "typefaceRequest", "Lkotlin/Function1;", "Lc2/w0;", "", "resolveTypeface", "Ln0/d3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lc2/u0;Lkotlin/jvm/functions/Function1;)Ln0/d3;", "Lf2/u;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lf2/u;", "b", "()Lf2/u;", "lock", "Lb2/b;", "Lb2/b;", "resultCache", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c2.v0 */
/* loaded from: classes.dex */
public final class C7419v0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C26283u lock = C26282t.m78022a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C5869b<TypefaceRequest, InterfaceC7421w0> resultCache = new C5869b<>(16);

    /* compiled from: FontFamilyResolver.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lc2/w0;", "finalResult", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lc2/w0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: c2.v0$a */
    public static final class a extends Lambda implements Function1<InterfaceC7421w0, Unit> {

        /* renamed from: e */
        public final /* synthetic */ TypefaceRequest f38353e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(TypefaceRequest typefaceRequest) {
            super(1);
            this.f38353e = typefaceRequest;
        }

        /* renamed from: a */
        public final void m31171a(@NotNull InterfaceC7421w0 interfaceC7421w0) {
            C26283u lock = C7419v0.this.getLock();
            C7419v0 c7419v0 = C7419v0.this;
            TypefaceRequest typefaceRequest = this.f38353e;
            synchronized (lock) {
                try {
                    if (interfaceC7421w0.getCacheable()) {
                        c7419v0.resultCache.m26506e(typefaceRequest, interfaceC7421w0);
                    } else {
                        c7419v0.resultCache.m26507f(typefaceRequest);
                    }
                    Unit unit = Unit.f159932a;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC7421w0 interfaceC7421w0) {
            m31171a(interfaceC7421w0);
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final C26283u getLock() {
        return this.lock;
    }

    @NotNull
    /* renamed from: c */
    public final InterfaceC53426d3<Object> m31170c(@NotNull TypefaceRequest typefaceRequest, @NotNull Function1<? super Function1<? super InterfaceC7421w0, Unit>, ? extends InterfaceC7421w0> resolveTypeface) {
        synchronized (this.lock) {
            InterfaceC7421w0 interfaceC7421w0M26505d = this.resultCache.m26505d(typefaceRequest);
            if (interfaceC7421w0M26505d != null) {
                if (interfaceC7421w0M26505d.getCacheable()) {
                    return interfaceC7421w0M26505d;
                }
                this.resultCache.m26507f(typefaceRequest);
            }
            try {
                InterfaceC7421w0 interfaceC7421w0Invoke = resolveTypeface.invoke(new a(typefaceRequest));
                synchronized (this.lock) {
                    try {
                        if (this.resultCache.m26505d(typefaceRequest) == null && interfaceC7421w0Invoke.getCacheable()) {
                            this.resultCache.m26506e(typefaceRequest, interfaceC7421w0Invoke);
                        }
                        Unit unit = Unit.f159932a;
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                return interfaceC7421w0Invoke;
            } catch (Exception e14) {
                throw new IllegalStateException("Could not load font", e14);
            }
        }
    }
}
