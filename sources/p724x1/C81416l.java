package p724x1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.AbstractC7402n;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p307i2.C33521l;
import p396l2.InterfaceC42755d;
import p724x1.C81400d;

/* compiled from: MultiParagraphIntrinsics.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R#\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010 \u001a\u00020\u001c8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0018\u0010\u001fR\u001b\u0010\"\u001a\u00020\u001c8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b!\u0010\u001fR \u0010%\u001a\b\u0012\u0004\u0012\u00020#0\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b$\u0010\u001bR\u0014\u0010(\u001a\u00020&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010'¨\u0006)"}, m122960d2 = {"Lx1/l;", "Lx1/s;", "Lx1/d;", "annotatedString", "Lx1/v0;", "style", "", "Lx1/d$c;", "Lx1/x;", "placeholders", "Ll2/d;", "density", "Lc2/n$b;", "fontFamilyResolver", "<init>", "(Lx1/d;Lx1/v0;Ljava/util/List;Ll2/d;Lc2/n$b;)V", "Lx1/v;", "defaultStyle", "h", "(Lx1/v;Lx1/v;)Lx1/v;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lx1/d;", "e", "()Lx1/d;", "b", "Ljava/util/List;", "g", "()Ljava/util/List;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/Lazy;", "()F", "minIntrinsicWidth", "d", "maxIntrinsicWidth", "Lx1/r;", PhoneLaunchActivity.TAG, "infoList", "", "()Z", "hasStaleResolvedFonts", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: x1.l */
/* loaded from: classes.dex */
public final class C81416l implements InterfaceC81430s {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C81400d annotatedString;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<C81400d.Range<Placeholder>> placeholders;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy minIntrinsicWidth;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Lazy maxIntrinsicWidth;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final List<ParagraphIntrinsicInfo> infoList;

    /* compiled from: MultiParagraphIntrinsics.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: x1.l$a */
    public static final class a extends Lambda implements Function0<Float> {
        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Float invoke() {
            ParagraphIntrinsicInfo paragraphIntrinsicInfo;
            InterfaceC81430s intrinsics;
            List<ParagraphIntrinsicInfo> listM257656f = C81416l.this.m257656f();
            if (listM257656f.isEmpty()) {
                paragraphIntrinsicInfo = null;
            } else {
                ParagraphIntrinsicInfo paragraphIntrinsicInfo2 = listM257656f.get(0);
                float fMo77986d = paragraphIntrinsicInfo2.getIntrinsics().mo77986d();
                int iM123529p = C41063f.m123529p(listM257656f);
                int i14 = 1;
                if (1 <= iM123529p) {
                    while (true) {
                        ParagraphIntrinsicInfo paragraphIntrinsicInfo3 = listM257656f.get(i14);
                        float fMo77986d2 = paragraphIntrinsicInfo3.getIntrinsics().mo77986d();
                        if (Float.compare(fMo77986d, fMo77986d2) < 0) {
                            paragraphIntrinsicInfo2 = paragraphIntrinsicInfo3;
                            fMo77986d = fMo77986d2;
                        }
                        if (i14 == iM123529p) {
                            break;
                        }
                        i14++;
                    }
                }
                paragraphIntrinsicInfo = paragraphIntrinsicInfo2;
            }
            ParagraphIntrinsicInfo paragraphIntrinsicInfo4 = paragraphIntrinsicInfo;
            return Float.valueOf((paragraphIntrinsicInfo4 == null || (intrinsics = paragraphIntrinsicInfo4.getIntrinsics()) == null) ? 0.0f : intrinsics.mo77986d());
        }
    }

    /* compiled from: MultiParagraphIntrinsics.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: x1.l$b */
    public static final class b extends Lambda implements Function0<Float> {
        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Float invoke() {
            ParagraphIntrinsicInfo paragraphIntrinsicInfo;
            InterfaceC81430s intrinsics;
            List<ParagraphIntrinsicInfo> listM257656f = C81416l.this.m257656f();
            if (listM257656f.isEmpty()) {
                paragraphIntrinsicInfo = null;
            } else {
                ParagraphIntrinsicInfo paragraphIntrinsicInfo2 = listM257656f.get(0);
                float fMo77985b = paragraphIntrinsicInfo2.getIntrinsics().mo77985b();
                int iM123529p = C41063f.m123529p(listM257656f);
                int i14 = 1;
                if (1 <= iM123529p) {
                    while (true) {
                        ParagraphIntrinsicInfo paragraphIntrinsicInfo3 = listM257656f.get(i14);
                        float fMo77985b2 = paragraphIntrinsicInfo3.getIntrinsics().mo77985b();
                        if (Float.compare(fMo77985b, fMo77985b2) < 0) {
                            paragraphIntrinsicInfo2 = paragraphIntrinsicInfo3;
                            fMo77985b = fMo77985b2;
                        }
                        if (i14 == iM123529p) {
                            break;
                        }
                        i14++;
                    }
                }
                paragraphIntrinsicInfo = paragraphIntrinsicInfo2;
            }
            ParagraphIntrinsicInfo paragraphIntrinsicInfo4 = paragraphIntrinsicInfo;
            return Float.valueOf((paragraphIntrinsicInfo4 == null || (intrinsics = paragraphIntrinsicInfo4.getIntrinsics()) == null) ? 0.0f : intrinsics.mo77985b());
        }
    }

    public C81416l(@NotNull C81400d c81400d, @NotNull TextStyle textStyle, @NotNull List<C81400d.Range<Placeholder>> list, @NotNull InterfaceC42755d interfaceC42755d, @NotNull AbstractC7402n.b bVar) {
        this.annotatedString = c81400d;
        this.placeholders = list;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.f159891f;
        this.minIntrinsicWidth = LazyKt__LazyJVMKt.m122955a(lazyThreadSafetyMode, new b());
        this.maxIntrinsicWidth = LazyKt__LazyJVMKt.m122955a(lazyThreadSafetyMode, new a());
        ParagraphStyle paragraphStyle = textStyle.getParagraphStyle();
        List<C81400d.Range<ParagraphStyle>> listM257553o = C81402e.m257553o(c81400d, paragraphStyle);
        ArrayList arrayList = new ArrayList(listM257553o.size());
        int size = listM257553o.size();
        for (int i14 = 0; i14 < size; i14++) {
            C81400d.Range<ParagraphStyle> range = listM257553o.get(i14);
            C81400d c81400dM257554p = C81402e.m257554p(c81400d, range.m257468h(), range.m257466f());
            arrayList.add(new ParagraphIntrinsicInfo(C81432t.m257752a(c81400dM257554p.getCom.expediagroup.ui.platform.mojo.protocol.model.TextNodeElement.JSON_PROPERTY_TEXT java.lang.String(), textStyle.m257806J(m257658h(range.m257467g(), paragraphStyle)), c81400dM257554p.m257429g(), C81418m.m257668b(m257657g(), range.m257468h(), range.m257466f()), interfaceC42755d, bVar), range.m257468h(), range.m257466f()));
        }
        this.infoList = arrayList;
    }

    @Override // p724x1.InterfaceC81430s
    /* renamed from: a */
    public boolean mo77984a() {
        List<ParagraphIntrinsicInfo> list = this.infoList;
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            if (list.get(i14).getIntrinsics().mo77984a()) {
                return true;
            }
        }
        return false;
    }

    @Override // p724x1.InterfaceC81430s
    /* renamed from: b */
    public float mo77985b() {
        return ((Number) this.minIntrinsicWidth.getValue()).floatValue();
    }

    @Override // p724x1.InterfaceC81430s
    /* renamed from: d */
    public float mo77986d() {
        return ((Number) this.maxIntrinsicWidth.getValue()).floatValue();
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final C81400d getAnnotatedString() {
        return this.annotatedString;
    }

    @NotNull
    /* renamed from: f */
    public final List<ParagraphIntrinsicInfo> m257656f() {
        return this.infoList;
    }

    @NotNull
    /* renamed from: g */
    public final List<C81400d.Range<Placeholder>> m257657g() {
        return this.placeholders;
    }

    /* renamed from: h */
    public final ParagraphStyle m257658h(ParagraphStyle style, ParagraphStyle defaultStyle) {
        return !C33521l.m99551j(style.getTextDirection(), C33521l.INSTANCE.m99560f()) ? style : ParagraphStyle.m257782b(style, 0, defaultStyle.getTextDirection(), 0L, null, null, null, 0, 0, null, 509, null);
    }
}
