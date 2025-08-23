package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.AbstractC7402n;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: FontFamilyResolver.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ:\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R \u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00170)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006-"}, m122960d2 = {"Lc2/p;", "Lc2/n$b;", "Lc2/k0;", "platformFontLoader", "Lc2/l0;", "platformResolveInterceptor", "Lc2/v0;", "typefaceRequestCache", "Lc2/u;", "fontListFontFamilyTypefaceAdapter", "Lc2/j0;", "platformFamilyTypefaceAdapter", "<init>", "(Lc2/k0;Lc2/l0;Lc2/v0;Lc2/u;Lc2/j0;)V", "Lc2/n;", "fontFamily", "Lc2/d0;", "fontWeight", "Lc2/y;", "fontStyle", "Lc2/z;", "fontSynthesis", "Ln0/d3;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lc2/n;Lc2/d0;II)Ln0/d3;", "Lc2/u0;", "typefaceRequest", "h", "(Lc2/u0;)Ln0/d3;", "Lc2/k0;", "g", "()Lc2/k0;", "b", "Lc2/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lc2/v0;", "d", "Lc2/u;", "e", "Lc2/j0;", "Lkotlin/Function1;", PhoneLaunchActivity.TAG, "Lkotlin/jvm/functions/Function1;", "createDefaultTypeface", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c2.p */
/* loaded from: classes.dex */
public final class C7406p implements AbstractC7402n.b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC7397k0 platformFontLoader;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC7399l0 platformResolveInterceptor;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C7419v0 typefaceRequestCache;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C7416u fontListFontFamilyTypefaceAdapter;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C7395j0 platformFamilyTypefaceAdapter;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final kotlin.jvm.functions.Function1<TypefaceRequest, Object> createDefaultTypeface;

    /* compiled from: FontFamilyResolver.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lc2/u0;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lc2/u0;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: c2.p$a */
    public static final class a extends Lambda implements kotlin.jvm.functions.Function1<TypefaceRequest, Object> {
        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull TypefaceRequest typefaceRequest) {
            return C7406p.this.m31139h(TypefaceRequest.m31160b(typefaceRequest, null, null, 0, 0, null, 30, null)).getValue();
        }
    }

    /* compiled from: FontFamilyResolver.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lkotlin/Function1;", "Lc2/w0;", "", "onAsyncCompletion", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function1;)Lc2/w0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: c2.p$b, reason: from Kotlin metadata */
    public static final class Function1 extends Lambda implements kotlin.jvm.functions.Function1<kotlin.jvm.functions.Function1<? super InterfaceC7421w0, ? extends Unit>, InterfaceC7421w0> {

        /* renamed from: e */
        public final /* synthetic */ TypefaceRequest f38324e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Function1(TypefaceRequest typefaceRequest) {
            super(1);
            this.f38324e = typefaceRequest;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC7421w0 invoke(@NotNull kotlin.jvm.functions.Function1<? super InterfaceC7421w0, Unit> function1) {
            InterfaceC7421w0 interfaceC7421w0M31159a = C7406p.this.fontListFontFamilyTypefaceAdapter.m31159a(this.f38324e, C7406p.this.getPlatformFontLoader(), function1, C7406p.this.createDefaultTypeface);
            if (interfaceC7421w0M31159a != null) {
                return interfaceC7421w0M31159a;
            }
            InterfaceC7421w0 interfaceC7421w0M31113a = C7406p.this.platformFamilyTypefaceAdapter.m31113a(this.f38324e, C7406p.this.getPlatformFontLoader(), function1, C7406p.this.createDefaultTypeface);
            if (interfaceC7421w0M31113a != null) {
                return interfaceC7421w0M31113a;
            }
            throw new IllegalStateException("Could not load font");
        }
    }

    public C7406p(@NotNull InterfaceC7397k0 interfaceC7397k0, @NotNull InterfaceC7399l0 interfaceC7399l0, @NotNull C7419v0 c7419v0, @NotNull C7416u c7416u, @NotNull C7395j0 c7395j0) {
        this.platformFontLoader = interfaceC7397k0;
        this.platformResolveInterceptor = interfaceC7399l0;
        this.typefaceRequestCache = c7419v0;
        this.fontListFontFamilyTypefaceAdapter = c7416u;
        this.platformFamilyTypefaceAdapter = c7395j0;
        this.createDefaultTypeface = new a();
    }

    @Override // kotlin.AbstractC7402n.b
    @NotNull
    /* renamed from: a */
    public InterfaceC53426d3<Object> mo31129a(AbstractC7402n fontFamily, @NotNull FontWeight fontWeight, int fontStyle, int fontSynthesis) {
        return m31139h(new TypefaceRequest(this.platformResolveInterceptor.m31114b(fontFamily), this.platformResolveInterceptor.mo31083a(fontWeight), this.platformResolveInterceptor.m31115c(fontStyle), this.platformResolveInterceptor.m31116d(fontSynthesis), this.platformFontLoader.getCacheKey(), null));
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final InterfaceC7397k0 getPlatformFontLoader() {
        return this.platformFontLoader;
    }

    /* renamed from: h */
    public final InterfaceC53426d3<Object> m31139h(TypefaceRequest typefaceRequest) {
        return this.typefaceRequestCache.m31170c(typefaceRequest, new Function1(typefaceRequest));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C7406p(InterfaceC7397k0 interfaceC7397k0, InterfaceC7399l0 interfaceC7399l0, C7419v0 c7419v0, C7416u c7416u, C7395j0 c7395j0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC7397k0, (i14 & 2) != 0 ? InterfaceC7399l0.INSTANCE.m31117a() : interfaceC7399l0, (i14 & 4) != 0 ? C7408q.m31145b() : c7419v0, (i14 & 8) != 0 ? new C7416u(C7408q.m31144a(), null, 2, 0 == true ? 1 : 0) : c7416u, (i14 & 16) != 0 ? new C7395j0() : c7395j0);
    }
}
