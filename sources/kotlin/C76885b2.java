package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p165d1.C21063i;
import p165d1.C21067m;
import p165d1.C21068n;
import p396l2.C42759h;
import p396l2.C42760i;
import p396l2.C42761j;
import p396l2.C42765n;
import p396l2.C42766o;
import p396l2.C42769r;
import p396l2.C42770s;

/* compiled from: VectorConverters.kt */
@Metadata(m122959d1 = {"\u0000ª\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aQ\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a'\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0000¢\u0006\u0004\b\r\u0010\u000e\" \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000f0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010\" \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000f0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010\" \u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000f0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0010\" \u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0010\" \u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00190\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0010\" \u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00190\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u0010\" \u0010$\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u00190\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0010\" \u0010'\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00190\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\u0010\" \u0010+\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020)0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010\u0010\"!\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000f0\u0006*\u00020,8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010-\"!\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000f0\u0006*\u00020/8F¢\u0006\u0006\u001a\u0004\b \u00100\"!\u0010.\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020)0\u0006*\u0002018F¢\u0006\u0006\u001a\u0004\b\u0016\u00102\"!\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000f0\u0006*\u0002038F¢\u0006\u0006\u001a\u0004\b#\u00104\"!\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0006*\u0002058F¢\u0006\u0006\u001a\u0004\b&\u00106\"!\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00190\u0006*\u0002078F¢\u0006\u0006\u001a\u0004\b\u001a\u00108\"!\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00190\u0006*\u0002098F¢\u0006\u0006\u001a\u0004\b\u0013\u0010:\"!\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u00190\u0006*\u00020;8F¢\u0006\u0006\u001a\u0004\b*\u0010<\"!\u0010.\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00190\u0006*\u00020=8F¢\u0006\u0006\u001a\u0004\b>\u0010?¨\u0006@"}, m122960d2 = {"T", "Lv/q;", "V", "Lkotlin/Function1;", "convertToVector", "convertFromVector", "Lv/z1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lv/z1;", "", "start", "stop", "fraction", "k", "(FFF)F", "Lv/m;", "Lv/z1;", "FloatToVector", "", "b", "IntToVector", "Ll2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "DpToVector", "Ll2/j;", "Lv/n;", "d", "DpOffsetToVector", "Ld1/m;", "e", "SizeToVector", "Ld1/g;", PhoneLaunchActivity.TAG, "OffsetToVector", "Ll2/n;", "g", "IntOffsetToVector", "Ll2/r;", "h", "IntSizeToVector", "Ld1/i;", "Lv/p;", "i", "RectToVector", "Lkotlin/Float$Companion;", "(Lkotlin/jvm/internal/FloatCompanionObject;)Lv/z1;", "VectorConverter", "Lkotlin/Int$Companion;", "(Lkotlin/jvm/internal/IntCompanionObject;)Lv/z1;", "Ld1/i$a;", "(Ld1/i$a;)Lv/z1;", "Ll2/h$a;", "(Ll2/h$a;)Lv/z1;", "Ll2/j$a;", "(Ll2/j$a;)Lv/z1;", "Ld1/m$a;", "(Ld1/m$a;)Lv/z1;", "Ld1/g$a;", "(Ld1/g$a;)Lv/z1;", "Ll2/n$a;", "(Ll2/n$a;)Lv/z1;", "Ll2/r$a;", "j", "(Ll2/r$a;)Lv/z1;", "animation-core_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: v.b2 */
/* loaded from: classes.dex */
public final class C76885b2 {

    /* renamed from: a */
    @NotNull
    public static final InterfaceC76972z1<Float, C76926m> f312081a = m240858a(e.f312094d, f.f312095d);

    /* renamed from: b */
    @NotNull
    public static final InterfaceC76972z1<Integer, C76926m> f312082b = m240858a(k.f312100d, l.f312101d);

    /* renamed from: c */
    @NotNull
    public static final InterfaceC76972z1<C42759h, C76926m> f312083c = m240858a(c.f312092d, d.f312093d);

    /* renamed from: d */
    @NotNull
    public static final InterfaceC76972z1<C42761j, C76930n> f312084d = m240858a(a.f312090d, b.f312091d);

    /* renamed from: e */
    @NotNull
    public static final InterfaceC76972z1<C21067m, C76930n> f312085e = m240858a(q.f312106d, r.f312107d);

    /* renamed from: f */
    @NotNull
    public static final InterfaceC76972z1<C21061g, C76930n> f312086f = m240858a(m.f312102d, n.f312103d);

    /* renamed from: g */
    @NotNull
    public static final InterfaceC76972z1<C42765n, C76930n> f312087g = m240858a(g.f312096d, h.f312097d);

    /* renamed from: h */
    @NotNull
    public static final InterfaceC76972z1<C42769r, C76930n> f312088h = m240858a(i.f312098d, j.f312099d);

    /* renamed from: i */
    @NotNull
    public static final InterfaceC76972z1<C21063i, C76938p> f312089i = m240858a(o.f312104d, p.f312105d);

    /* compiled from: VectorConverters.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ll2/j;", "it", "Lv/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)Lv/n;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v.b2$a */
    public static final class a extends Lambda implements Function1<C42761j, C76930n> {

        /* renamed from: d */
        public static final a f312090d = new a();

        public a() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final C76930n m240869a(long j14) {
            return new C76930n(C42761j.m134779e(j14), C42761j.m134780f(j14));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C76930n invoke(C42761j c42761j) {
            return m240869a(c42761j.getPackedValue());
        }
    }

    /* compiled from: VectorConverters.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lv/n;", "it", "Ll2/j;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/n;)J"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: v.b2$b */
    public static final class b extends Lambda implements Function1<C76930n, C42761j> {

        /* renamed from: d */
        public static final b f312091d = new b();

        public b() {
            super(1);
        }

        /* renamed from: a */
        public final long m240870a(@NotNull C76930n c76930n) {
            return C42760i.m134773a(C42759h.m134762p(c76930n.getV1()), C42759h.m134762p(c76930n.getV2()));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C42761j invoke(C76930n c76930n) {
            return C42761j.m134775a(m240870a(c76930n));
        }
    }

    /* compiled from: VectorConverters.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ll2/h;", "it", "Lv/m;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)Lv/m;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v.b2$c */
    public static final class c extends Lambda implements Function1<C42759h, C76926m> {

        /* renamed from: d */
        public static final c f312092d = new c();

        public c() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final C76926m m240871a(float f14) {
            return new C76926m(f14);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C76926m invoke(C42759h c42759h) {
            return m240871a(c42759h.m134769v());
        }
    }

    /* compiled from: VectorConverters.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lv/m;", "it", "Ll2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/m;)F"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v.b2$d */
    public static final class d extends Lambda implements Function1<C76926m, C42759h> {

        /* renamed from: d */
        public static final d f312093d = new d();

        public d() {
            super(1);
        }

        /* renamed from: a */
        public final float m240872a(@NotNull C76926m c76926m) {
            return C42759h.m134762p(c76926m.getValue());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C42759h invoke(C76926m c76926m) {
            return C42759h.m134760k(m240872a(c76926m));
        }
    }

    /* compiled from: VectorConverters.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "Lv/m;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)Lv/m;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v.b2$e */
    public static final class e extends Lambda implements Function1<Float, C76926m> {

        /* renamed from: d */
        public static final e f312094d = new e();

        public e() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final C76926m m240873a(float f14) {
            return new C76926m(f14);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C76926m invoke(Float f14) {
            return m240873a(f14.floatValue());
        }
    }

    /* compiled from: VectorConverters.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lv/m;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/m;)Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v.b2$f */
    public static final class f extends Lambda implements Function1<C76926m, Float> {

        /* renamed from: d */
        public static final f f312095d = new f();

        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Float invoke(@NotNull C76926m c76926m) {
            return Float.valueOf(c76926m.getValue());
        }
    }

    /* compiled from: VectorConverters.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ll2/n;", "it", "Lv/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)Lv/n;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v.b2$g */
    public static final class g extends Lambda implements Function1<C42765n, C76930n> {

        /* renamed from: d */
        public static final g f312096d = new g();

        public g() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final C76930n m240875a(long j14) {
            return new C76930n(C42765n.m134810j(j14), C42765n.m134811k(j14));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C76930n invoke(C42765n c42765n) {
            return m240875a(c42765n.getPackedValue());
        }
    }

    /* compiled from: VectorConverters.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lv/n;", "it", "Ll2/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/n;)J"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: v.b2$h */
    public static final class h extends Lambda implements Function1<C76930n, C42765n> {

        /* renamed from: d */
        public static final h f312097d = new h();

        public h() {
            super(1);
        }

        /* renamed from: a */
        public final long m240876a(@NotNull C76930n c76930n) {
            return C42766o.m134819a(Math.round(c76930n.getV1()), Math.round(c76930n.getV2()));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C42765n invoke(C76930n c76930n) {
            return C42765n.m134802b(m240876a(c76930n));
        }
    }

    /* compiled from: VectorConverters.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ll2/r;", "it", "Lv/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)Lv/n;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v.b2$i */
    public static final class i extends Lambda implements Function1<C42769r, C76930n> {

        /* renamed from: d */
        public static final i f312098d = new i();

        public i() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final C76930n m240877a(long j14) {
            return new C76930n(C42769r.m134846g(j14), C42769r.m134845f(j14));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C76930n invoke(C42769r c42769r) {
            return m240877a(c42769r.getPackedValue());
        }
    }

    /* compiled from: VectorConverters.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lv/n;", "it", "Ll2/r;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/n;)J"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: v.b2$j */
    public static final class j extends Lambda implements Function1<C76930n, C42769r> {

        /* renamed from: d */
        public static final j f312099d = new j();

        public j() {
            super(1);
        }

        /* renamed from: a */
        public final long m240878a(@NotNull C76930n c76930n) {
            return C42770s.m134851a(C41123b.m123969g(Math.round(c76930n.getV1()), 0), C41123b.m123969g(Math.round(c76930n.getV2()), 0));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C42769r invoke(C76930n c76930n) {
            return C42769r.m134841b(m240878a(c76930n));
        }
    }

    /* compiled from: VectorConverters.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "Lv/m;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Lv/m;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v.b2$k */
    public static final class k extends Lambda implements Function1<Integer, C76926m> {

        /* renamed from: d */
        public static final k f312100d = new k();

        public k() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final C76926m m240879a(int i14) {
            return new C76926m(i14);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C76926m invoke(Integer num) {
            return m240879a(num.intValue());
        }
    }

    /* compiled from: VectorConverters.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lv/m;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/m;)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v.b2$l */
    public static final class l extends Lambda implements Function1<C76926m, Integer> {

        /* renamed from: d */
        public static final l f312101d = new l();

        public l() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(@NotNull C76926m c76926m) {
            return Integer.valueOf((int) c76926m.getValue());
        }
    }

    /* compiled from: VectorConverters.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld1/g;", "it", "Lv/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)Lv/n;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v.b2$m */
    public static final class m extends Lambda implements Function1<C21061g, C76930n> {

        /* renamed from: d */
        public static final m f312102d = new m();

        public m() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final C76930n m240881a(long j14) {
            return new C76930n(C21061g.m61896m(j14), C21061g.m61897n(j14));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C76930n invoke(C21061g c21061g) {
            return m240881a(c21061g.getPackedValue());
        }
    }

    /* compiled from: VectorConverters.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lv/n;", "it", "Ld1/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/n;)J"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v.b2$n */
    public static final class n extends Lambda implements Function1<C76930n, C21061g> {

        /* renamed from: d */
        public static final n f312103d = new n();

        public n() {
            super(1);
        }

        /* renamed from: a */
        public final long m240882a(@NotNull C76930n c76930n) {
            return C21062h.m61909a(c76930n.getV1(), c76930n.getV2());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C21061g invoke(C76930n c76930n) {
            return C21061g.m61887d(m240882a(c76930n));
        }
    }

    /* compiled from: VectorConverters.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld1/i;", "it", "Lv/p;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ld1/i;)Lv/p;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v.b2$o */
    public static final class o extends Lambda implements Function1<C21063i, C76938p> {

        /* renamed from: d */
        public static final o f312104d = new o();

        public o() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C76938p invoke(@NotNull C21063i c21063i) {
            return new C76938p(c21063i.m61930o(), c21063i.m61933r(), c21063i.m61931p(), c21063i.m61924i());
        }
    }

    /* compiled from: VectorConverters.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lv/p;", "it", "Ld1/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/p;)Ld1/i;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v.b2$p */
    public static final class p extends Lambda implements Function1<C76938p, C21063i> {

        /* renamed from: d */
        public static final p f312105d = new p();

        public p() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C21063i invoke(@NotNull C76938p c76938p) {
            return new C21063i(c76938p.getV1(), c76938p.getV2(), c76938p.getV3(), c76938p.getV4());
        }
    }

    /* compiled from: VectorConverters.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld1/m;", "it", "Lv/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)Lv/n;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v.b2$q */
    public static final class q extends Lambda implements Function1<C21067m, C76930n> {

        /* renamed from: d */
        public static final q f312106d = new q();

        public q() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final C76930n m240885a(long j14) {
            return new C76930n(C21067m.m61968i(j14), C21067m.m61966g(j14));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C76930n invoke(C21067m c21067m) {
            return m240885a(c21067m.getPackedValue());
        }
    }

    /* compiled from: VectorConverters.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lv/n;", "it", "Ld1/m;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/n;)J"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v.b2$r */
    public static final class r extends Lambda implements Function1<C76930n, C21067m> {

        /* renamed from: d */
        public static final r f312107d = new r();

        public r() {
            super(1);
        }

        /* renamed from: a */
        public final long m240886a(@NotNull C76930n c76930n) {
            return C21068n.m61976a(c76930n.getV1(), c76930n.getV2());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C21067m invoke(C76930n c76930n) {
            return C21067m.m61962c(m240886a(c76930n));
        }
    }

    @NotNull
    /* renamed from: a */
    public static final <T, V extends AbstractC76942q> InterfaceC76972z1<T, V> m240858a(@NotNull Function1<? super T, ? extends V> function1, @NotNull Function1<? super V, ? extends T> function12) {
        return new C76881a2(function1, function12);
    }

    @NotNull
    /* renamed from: b */
    public static final InterfaceC76972z1<C21061g, C76930n> m240859b(@NotNull C21061g.Companion companion) {
        return f312086f;
    }

    @NotNull
    /* renamed from: c */
    public static final InterfaceC76972z1<C21063i, C76938p> m240860c(@NotNull C21063i.Companion companion) {
        return f312089i;
    }

    @NotNull
    /* renamed from: d */
    public static final InterfaceC76972z1<C21067m, C76930n> m240861d(@NotNull C21067m.Companion companion) {
        return f312085e;
    }

    @NotNull
    /* renamed from: e */
    public static final InterfaceC76972z1<Float, C76926m> m240862e(@NotNull FloatCompanionObject floatCompanionObject) {
        return f312081a;
    }

    @NotNull
    /* renamed from: f */
    public static final InterfaceC76972z1<Integer, C76926m> m240863f(@NotNull IntCompanionObject intCompanionObject) {
        return f312082b;
    }

    @NotNull
    /* renamed from: g */
    public static final InterfaceC76972z1<C42759h, C76926m> m240864g(@NotNull C42759h.Companion companion) {
        return f312083c;
    }

    @NotNull
    /* renamed from: h */
    public static final InterfaceC76972z1<C42761j, C76930n> m240865h(@NotNull C42761j.Companion companion) {
        return f312084d;
    }

    @NotNull
    /* renamed from: i */
    public static final InterfaceC76972z1<C42765n, C76930n> m240866i(@NotNull C42765n.Companion companion) {
        return f312087g;
    }

    @NotNull
    /* renamed from: j */
    public static final InterfaceC76972z1<C42769r, C76930n> m240867j(@NotNull C42769r.Companion companion) {
        return f312088h;
    }

    /* renamed from: k */
    public static final float m240868k(float f14, float f15, float f16) {
        return (f14 * (1 - f16)) + (f15 * f16);
    }
}
