package p724x1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import cu3.C20691b;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p723x0.InterfaceC81233k;

/* compiled from: AnnotatedString.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\f\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u0000 ?2\u00020\u0001:\u0003\u0014CDB[\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u0004\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0005\u0018\u00010\u0004\u0012\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\n0\u0005\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rB=\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004\u0012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00050\u0004¢\u0006\u0004\b\f\u0010\u0010J\u0018\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001aø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u0000H\u0087\u0002¢\u0006\u0004\b\u001f\u0010 J1\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00050\u00042\u0006\u0010!\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u0011¢\u0006\u0004\b$\u0010%J%\u0010'\u001a\u00020&2\u0006\u0010!\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u0011¢\u0006\u0004\b'\u0010(J)\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00050\u00042\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u0011¢\u0006\u0004\b)\u0010*J)\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0\u00050\u00042\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u0011¢\u0006\u0004\b,\u0010*J+\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0\u00050\u00042\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u0011H\u0007¢\u0006\u0004\b.\u0010*J)\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0\u00050\u00042\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u0011¢\u0006\u0004\b0\u0010*J\u001d\u00101\u001a\u00020&2\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u0011¢\u0006\u0004\b1\u00102J\u001a\u00103\u001a\u00020&2\b\u0010\u001e\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0011H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0002H\u0016¢\u0006\u0004\b7\u00108J\u0015\u00109\u001a\u00020&2\u0006\u0010\u001e\u001a\u00020\u0000¢\u0006\u0004\b9\u0010:R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u0010;\u001a\u0004\b<\u00108R(\u0010\u0007\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R(\u0010\t\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0005\u0018\u00010\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bA\u0010>\u001a\u0004\bA\u0010@R*\u0010\u000b\u001a\u0012\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\n0\u0005\u0018\u00010\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bB\u0010>\u001a\u0004\bC\u0010@R\u001d\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00048F¢\u0006\u0006\u001a\u0004\bB\u0010@R\u001d\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00050\u00048F¢\u0006\u0006\u001a\u0004\b=\u0010@R\u0014\u0010E\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bD\u00106\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006F"}, m122960d2 = {"Lx1/d;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "Lx1/d$c;", "Lx1/e0;", "spanStylesOrNull", "Lx1/v;", "paragraphStylesOrNull", "", "annotations", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "spanStyles", "paragraphStyles", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)C", "startIndex", "endIndex", "r", "(II)Lx1/d;", "Lx1/t0;", "range", "s", "(J)Lx1/d;", "other", "q", "(Lx1/d;)Lx1/d;", "tag", "start", "end", "j", "(Ljava/lang/String;II)Ljava/util/List;", "", "p", "(Ljava/lang/String;II)Z", "i", "(II)Ljava/util/List;", "Lx1/x0;", "l", "Lx1/y0;", "m", "Lx1/i;", "d", "o", "(II)Z", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "n", "(Lx1/d;)Z", "Ljava/lang/String;", "k", "e", "Ljava/util/List;", "h", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "g", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "length", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: x1.d */
/* loaded from: classes.dex */
public final class C81400d implements CharSequence {

    /* renamed from: i */
    @NotNull
    public static final InterfaceC81233k<C81400d, ?> f336344i = C81401d0.m257477h();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String text;

    /* renamed from: e, reason: from kotlin metadata */
    public final List<Range<SpanStyle>> spanStylesOrNull;

    /* renamed from: f, reason: from kotlin metadata */
    public final List<Range<ParagraphStyle>> paragraphStylesOrNull;

    /* renamed from: g, reason: from kotlin metadata */
    public final List<Range<? extends Object>> annotations;

    /* compiled from: Comparisons.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"<anonymous>", "", "T", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: x1.d$d */
    public static final class d<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t14, T t15) {
            return C20691b.m60631d(Integer.valueOf(((Range) t14).m257468h()), Integer.valueOf(((Range) t15).m257468h()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C81400d(@NotNull String str, List<Range<SpanStyle>> list, List<Range<ParagraphStyle>> list2, List<? extends Range<? extends Object>> list3) {
        List listF1;
        this.text = str;
        this.spanStylesOrNull = list;
        this.paragraphStylesOrNull = list2;
        this.annotations = list3;
        if (list2 == null || (listF1 = CollectionsKt.m123330f1(list2, new d())) == null) {
            return;
        }
        int size = listF1.size();
        int iM257466f = -1;
        for (int i14 = 0; i14 < size; i14++) {
            Range range = (Range) listF1.get(i14);
            if (range.m257468h() < iM257466f) {
                throw new IllegalArgumentException("ParagraphStyle should not overlap");
            }
            if (range.m257466f() > this.text.length()) {
                throw new IllegalArgumentException(("ParagraphStyle range [" + range.m257468h() + ", " + range.m257466f() + ") is out of boundary").toString());
            }
            iM257466f = range.m257466f();
        }
    }

    /* renamed from: a */
    public char m257423a(int index) {
        return this.text.charAt(index);
    }

    /* renamed from: b */
    public final List<Range<? extends Object>> m257424b() {
        return this.annotations;
    }

    /* renamed from: c */
    public int m257425c() {
        return this.text.length();
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ char charAt(int i14) {
        return m257423a(i14);
    }

    @NotNull
    /* renamed from: d */
    public final List<Range<AbstractC81410i>> m257426d(int start, int end) {
        List listM123527n;
        List<Range<? extends Object>> list = this.annotations;
        if (list != null) {
            listM123527n = new ArrayList(list.size());
            int size = list.size();
            for (int i14 = 0; i14 < size; i14++) {
                Range<? extends Object> range = list.get(i14);
                Range<? extends Object> range2 = range;
                if ((range2.m257467g() instanceof AbstractC81410i) && C81402e.m257552n(start, end, range2.m257468h(), range2.m257466f())) {
                    listM123527n.add(range);
                }
            }
        } else {
            listM123527n = C41063f.m123527n();
        }
        Intrinsics.m123813h(listM123527n, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.LinkAnnotation>>");
        return listM123527n;
    }

    @NotNull
    /* renamed from: e */
    public final List<Range<ParagraphStyle>> m257427e() {
        List<Range<ParagraphStyle>> list = this.paragraphStylesOrNull;
        return list == null ? C41063f.m123527n() : list;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C81400d)) {
            return false;
        }
        C81400d c81400d = (C81400d) other;
        return Intrinsics.m123810e(this.text, c81400d.text) && Intrinsics.m123810e(this.spanStylesOrNull, c81400d.spanStylesOrNull) && Intrinsics.m123810e(this.paragraphStylesOrNull, c81400d.paragraphStylesOrNull) && Intrinsics.m123810e(this.annotations, c81400d.annotations);
    }

    /* renamed from: f */
    public final List<Range<ParagraphStyle>> m257428f() {
        return this.paragraphStylesOrNull;
    }

    @NotNull
    /* renamed from: g */
    public final List<Range<SpanStyle>> m257429g() {
        List<Range<SpanStyle>> list = this.spanStylesOrNull;
        return list == null ? C41063f.m123527n() : list;
    }

    /* renamed from: h */
    public final List<Range<SpanStyle>> m257430h() {
        return this.spanStylesOrNull;
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        List<Range<SpanStyle>> list = this.spanStylesOrNull;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        List<Range<ParagraphStyle>> list2 = this.paragraphStylesOrNull;
        int iHashCode3 = (iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31;
        List<Range<? extends Object>> list3 = this.annotations;
        return iHashCode3 + (list3 != null ? list3.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i */
    public final List<Range<String>> m257431i(int start, int end) {
        List listM123527n;
        List<Range<? extends Object>> list = this.annotations;
        if (list != null) {
            listM123527n = new ArrayList(list.size());
            int size = list.size();
            for (int i14 = 0; i14 < size; i14++) {
                Range<? extends Object> range = list.get(i14);
                Range<? extends Object> range2 = range;
                if ((range2.m257467g() instanceof String) && C81402e.m257552n(start, end, range2.m257468h(), range2.m257466f())) {
                    listM123527n.add(range);
                }
            }
        } else {
            listM123527n = C41063f.m123527n();
        }
        Intrinsics.m123813h(listM123527n, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<kotlin.String>>");
        return listM123527n;
    }

    @NotNull
    /* renamed from: j */
    public final List<Range<String>> m257432j(@NotNull String tag, int start, int end) {
        List listM123527n;
        List<Range<? extends Object>> list = this.annotations;
        if (list != null) {
            listM123527n = new ArrayList(list.size());
            int size = list.size();
            for (int i14 = 0; i14 < size; i14++) {
                Range<? extends Object> range = list.get(i14);
                Range<? extends Object> range2 = range;
                if ((range2.m257467g() instanceof String) && Intrinsics.m123810e(tag, range2.getTag()) && C81402e.m257552n(start, end, range2.m257468h(), range2.m257466f())) {
                    listM123527n.add(range);
                }
            }
        } else {
            listM123527n = C41063f.m123527n();
        }
        Intrinsics.m123813h(listM123527n, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<kotlin.String>>");
        return listM123527n;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    /* renamed from: l */
    public final List<Range<AbstractC81441x0>> m257434l(int start, int end) {
        List listM123527n;
        List<Range<? extends Object>> list = this.annotations;
        if (list != null) {
            listM123527n = new ArrayList(list.size());
            int size = list.size();
            for (int i14 = 0; i14 < size; i14++) {
                Range<? extends Object> range = list.get(i14);
                Range<? extends Object> range2 = range;
                if ((range2.m257467g() instanceof AbstractC81441x0) && C81402e.m257552n(start, end, range2.m257468h(), range2.m257466f())) {
                    listM123527n.add(range);
                }
            }
        } else {
            listM123527n = C41063f.m123527n();
        }
        Intrinsics.m123813h(listM123527n, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.TtsAnnotation>>");
        return listM123527n;
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
        return m257425c();
    }

    @Deprecated
    @NotNull
    /* renamed from: m */
    public final List<Range<UrlAnnotation>> m257435m(int start, int end) {
        List listM123527n;
        List<Range<? extends Object>> list = this.annotations;
        if (list != null) {
            listM123527n = new ArrayList(list.size());
            int size = list.size();
            for (int i14 = 0; i14 < size; i14++) {
                Range<? extends Object> range = list.get(i14);
                Range<? extends Object> range2 = range;
                if ((range2.m257467g() instanceof UrlAnnotation) && C81402e.m257552n(start, end, range2.m257468h(), range2.m257466f())) {
                    listM123527n.add(range);
                }
            }
        } else {
            listM123527n = C41063f.m123527n();
        }
        Intrinsics.m123813h(listM123527n, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.UrlAnnotation>>");
        return listM123527n;
    }

    /* renamed from: n */
    public final boolean m257436n(@NotNull C81400d other) {
        return Intrinsics.m123810e(this.annotations, other.annotations);
    }

    /* renamed from: o */
    public final boolean m257437o(int start, int end) {
        List<Range<? extends Object>> list = this.annotations;
        if (list != null) {
            int size = list.size();
            for (int i14 = 0; i14 < size; i14++) {
                Range<? extends Object> range = list.get(i14);
                if ((range.m257467g() instanceof AbstractC81410i) && C81402e.m257552n(start, end, range.m257468h(), range.m257466f())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: p */
    public final boolean m257438p(@NotNull String tag, int start, int end) {
        List<Range<? extends Object>> list = this.annotations;
        if (list != null) {
            int size = list.size();
            for (int i14 = 0; i14 < size; i14++) {
                Range<? extends Object> range = list.get(i14);
                if ((range.m257467g() instanceof String) && Intrinsics.m123810e(tag, range.getTag()) && C81402e.m257552n(start, end, range.m257468h(), range.m257466f())) {
                    return true;
                }
            }
        }
        return false;
    }

    @NotNull
    /* renamed from: q */
    public final C81400d m257439q(@NotNull C81400d other) {
        a aVar = new a(this);
        aVar.m257449h(other);
        return aVar.m257458q();
    }

    @Override // java.lang.CharSequence
    @NotNull
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public C81400d subSequence(int startIndex, int endIndex) {
        if (startIndex <= endIndex) {
            if (startIndex == 0 && endIndex == this.text.length()) {
                return this;
            }
            String strSubstring = this.text.substring(startIndex, endIndex);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return new C81400d(strSubstring, C81402e.m257548j(this.spanStylesOrNull, startIndex, endIndex), C81402e.m257548j(this.paragraphStylesOrNull, startIndex, endIndex), C81402e.m257548j(this.annotations, startIndex, endIndex));
        }
        throw new IllegalArgumentException(("start (" + startIndex + ") should be less or equal to end (" + endIndex + ')').toString());
    }

    @NotNull
    /* renamed from: s */
    public final C81400d m257441s(long range) {
        return subSequence(C81433t0.m257765l(range), C81433t0.m257764k(range));
    }

    @Override // java.lang.CharSequence
    @NotNull
    public String toString() {
        return this.text;
    }

    /* compiled from: AnnotatedString.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B'\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u000bJ\u0010\u0010\f\u001a\u00028\u0000HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ>\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000fJ\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\f\u0010\u001a\u001a\u0004\b\u001b\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001c\u001a\u0004\b\u001d\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001c\u001a\u0004\b\u001e\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001f\u001a\u0004\b \u0010\u0014¨\u0006!"}, m122960d2 = {"Lx1/d$c;", "T", "", "item", "", "start", "end", "", "tag", "<init>", "(Ljava/lang/Object;IILjava/lang/String;)V", "(Ljava/lang/Object;II)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/Object;", "b", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "(Ljava/lang/Object;IILjava/lang/String;)Lx1/d$c;", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Object;", "g", "I", "h", PhoneLaunchActivity.TAG, "Ljava/lang/String;", "i", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: x1.d$c, reason: from toString */
    public static final /* data */ class Range<T> {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final T item;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int start;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int end;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String tag;

        public Range(T t14, int i14, int i15, @NotNull String str) {
            this.item = t14;
            this.start = i14;
            this.end = i15;
            this.tag = str;
            if (i14 > i15) {
                throw new IllegalArgumentException("Reversed range is not supported");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: e */
        public static /* synthetic */ Range m257461e(Range range, Object obj, int i14, int i15, String str, int i16, Object obj2) {
            if ((i16 & 1) != 0) {
                obj = range.item;
            }
            if ((i16 & 2) != 0) {
                i14 = range.start;
            }
            if ((i16 & 4) != 0) {
                i15 = range.end;
            }
            if ((i16 & 8) != 0) {
                str = range.tag;
            }
            return range.m257465d(obj, i14, i15, str);
        }

        /* renamed from: a */
        public final T m257462a() {
            return this.item;
        }

        /* renamed from: b, reason: from getter */
        public final int getStart() {
            return this.start;
        }

        /* renamed from: c, reason: from getter */
        public final int getEnd() {
            return this.end;
        }

        @NotNull
        /* renamed from: d */
        public final Range<T> m257465d(T item, int start, int end, @NotNull String tag) {
            return new Range<>(item, start, end, tag);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Range)) {
                return false;
            }
            Range range = (Range) other;
            return Intrinsics.m123810e(this.item, range.item) && this.start == range.start && this.end == range.end && Intrinsics.m123810e(this.tag, range.tag);
        }

        /* renamed from: f */
        public final int m257466f() {
            return this.end;
        }

        /* renamed from: g */
        public final T m257467g() {
            return this.item;
        }

        /* renamed from: h */
        public final int m257468h() {
            return this.start;
        }

        public int hashCode() {
            T t14 = this.item;
            return ((((((t14 == null ? 0 : t14.hashCode()) * 31) + Integer.hashCode(this.start)) * 31) + Integer.hashCode(this.end)) * 31) + this.tag.hashCode();
        }

        @NotNull
        /* renamed from: i, reason: from getter */
        public final String getTag() {
            return this.tag;
        }

        @NotNull
        public String toString() {
            return "Range(item=" + this.item + ", start=" + this.start + ", end=" + this.end + ", tag=" + this.tag + ')';
        }

        public Range(T t14, int i14, int i15) {
            this(t14, i14, i15, "");
        }
    }

    /* compiled from: AnnotatedString.kt */
    @Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0010\f\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001%B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\u000bJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\tJ\u0019\u0010\u000f\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0013\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\n¢\u0006\u0004\b\u0019\u0010\u000bJ%\u0010\u001a\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ%\u0010!\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020 2\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003¢\u0006\u0004\b!\u0010\"J-\u0010%\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b'\u0010(J\u001d\u0010)\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u0007¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\u00032\u0006\u0010,\u001a\u00020+H\u0007¢\u0006\u0004\b-\u0010.J\u0015\u00101\u001a\u00020\u00032\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\f¢\u0006\u0004\b3\u00104J\u0015\u00106\u001a\u00020\f2\u0006\u00105\u001a\u00020\u0003¢\u0006\u0004\b6\u0010\u0006J\r\u00107\u001a\u00020\n¢\u0006\u0004\b7\u00108R\u0018\u0010\b\u001a\u000609j\u0002`:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010;R \u0010?\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0=0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010>R \u0010@\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0=0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010>R\"\u0010B\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020A0=0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010>R\"\u0010C\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020A0=0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010>R\u0011\u0010F\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\bD\u0010E¨\u0006G"}, m122960d2 = {"Lx1/d$a;", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "", "capacity", "<init>", "(I)V", "", TextNodeElement.JSON_PROPERTY_TEXT, "(Ljava/lang/String;)V", "Lx1/d;", "(Lx1/d;)V", "", "g", "", "e", "(Ljava/lang/CharSequence;)Lx1/d$a;", "start", "end", PhoneLaunchActivity.TAG, "(Ljava/lang/CharSequence;II)Lx1/d$a;", "", "char", "d", "(C)Lx1/d$a;", "h", "i", "(Lx1/d;II)V", "Lx1/e0;", "style", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lx1/e0;II)V", "Lx1/v;", "b", "(Lx1/v;II)V", "tag", "annotation", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;II)V", "o", "(Lx1/e0;)I", "n", "(Ljava/lang/String;Ljava/lang/String;)I", "Lx1/y0;", "urlAnnotation", "p", "(Lx1/y0;)I", "Lx1/i;", "link", "m", "(Lx1/i;)I", "k", "()V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "l", "q", "()Lx1/d;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "Ljava/lang/StringBuilder;", "", "Lx1/d$a$a;", "Ljava/util/List;", "spanStyles", "paragraphStyles", "", "annotations", "styleStack", "j", "()I", "length", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: x1.d$a */
    public static final class a implements Appendable {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final StringBuilder text;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final List<MutableRange<SpanStyle>> spanStyles;

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public final List<MutableRange<ParagraphStyle>> paragraphStyles;

        /* renamed from: g, reason: from kotlin metadata */
        @NotNull
        public final List<MutableRange<? extends Object>> annotations;

        /* renamed from: h, reason: from kotlin metadata */
        @NotNull
        public final List<MutableRange<? extends Object>> styleStack;

        public a(int i14) {
            this.text = new StringBuilder(i14);
            this.spanStyles = new ArrayList();
            this.paragraphStyles = new ArrayList();
            this.annotations = new ArrayList();
            this.styleStack = new ArrayList();
        }

        /* renamed from: a */
        public final void m257442a(@NotNull String tag, @NotNull String annotation, int start, int end) {
            this.annotations.add(new MutableRange<>(annotation, start, end, tag));
        }

        /* renamed from: b */
        public final void m257443b(@NotNull ParagraphStyle style, int start, int end) {
            this.paragraphStyles.add(new MutableRange<>(style, start, end, null, 8, null));
        }

        /* renamed from: c */
        public final void m257444c(@NotNull SpanStyle style, int start, int end) {
            this.spanStyles.add(new MutableRange<>(style, start, end, null, 8, null));
        }

        @Override // java.lang.Appendable
        @NotNull
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public a append(char c14) {
            this.text.append(c14);
            return this;
        }

        @Override // java.lang.Appendable
        @NotNull
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public a append(CharSequence text) {
            if (text instanceof C81400d) {
                m257449h((C81400d) text);
                return this;
            }
            this.text.append(text);
            return this;
        }

        @Override // java.lang.Appendable
        @NotNull
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public a append(CharSequence text, int start, int end) {
            if (text instanceof C81400d) {
                m257450i((C81400d) text, start, end);
                return this;
            }
            this.text.append(text, start, end);
            return this;
        }

        /* renamed from: g */
        public final void m257448g(@NotNull String text) {
            this.text.append(text);
        }

        /* renamed from: h */
        public final void m257449h(@NotNull C81400d text) {
            int length = this.text.length();
            this.text.append(text.getText());
            List<Range<SpanStyle>> listM257430h = text.m257430h();
            if (listM257430h != null) {
                int size = listM257430h.size();
                for (int i14 = 0; i14 < size; i14++) {
                    Range<SpanStyle> range = listM257430h.get(i14);
                    m257444c(range.m257467g(), range.m257468h() + length, range.m257466f() + length);
                }
            }
            List<Range<ParagraphStyle>> listM257428f = text.m257428f();
            if (listM257428f != null) {
                int size2 = listM257428f.size();
                for (int i15 = 0; i15 < size2; i15++) {
                    Range<ParagraphStyle> range2 = listM257428f.get(i15);
                    m257443b(range2.m257467g(), range2.m257468h() + length, range2.m257466f() + length);
                }
            }
            List<Range<? extends Object>> listM257424b = text.m257424b();
            if (listM257424b != null) {
                int size3 = listM257424b.size();
                for (int i16 = 0; i16 < size3; i16++) {
                    Range<? extends Object> range3 = listM257424b.get(i16);
                    this.annotations.add(new MutableRange<>(range3.m257467g(), range3.m257468h() + length, range3.m257466f() + length, range3.getTag()));
                }
            }
        }

        /* renamed from: i */
        public final void m257450i(@NotNull C81400d text, int start, int end) {
            int length = this.text.length();
            this.text.append((CharSequence) text.getText(), start, end);
            List listM257551m = C81402e.m257551m(text, start, end);
            if (listM257551m != null) {
                int size = listM257551m.size();
                for (int i14 = 0; i14 < size; i14++) {
                    Range range = (Range) listM257551m.get(i14);
                    m257444c((SpanStyle) range.m257467g(), range.m257468h() + length, range.m257466f() + length);
                }
            }
            List listM257550l = C81402e.m257550l(text, start, end);
            if (listM257550l != null) {
                int size2 = listM257550l.size();
                for (int i15 = 0; i15 < size2; i15++) {
                    Range range2 = (Range) listM257550l.get(i15);
                    m257443b((ParagraphStyle) range2.m257467g(), range2.m257468h() + length, range2.m257466f() + length);
                }
            }
            List listM257549k = C81402e.m257549k(text, start, end);
            if (listM257549k != null) {
                int size3 = listM257549k.size();
                for (int i16 = 0; i16 < size3; i16++) {
                    Range range3 = (Range) listM257549k.get(i16);
                    this.annotations.add(new MutableRange<>(range3.m257467g(), range3.m257468h() + length, range3.m257466f() + length, range3.getTag()));
                }
            }
        }

        /* renamed from: j */
        public final int m257451j() {
            return this.text.length();
        }

        /* renamed from: k */
        public final void m257452k() {
            if (this.styleStack.isEmpty()) {
                throw new IllegalStateException("Nothing to pop.");
            }
            this.styleStack.remove(r0.size() - 1).m257459a(this.text.length());
        }

        /* renamed from: l */
        public final void m257453l(int index) {
            if (index < this.styleStack.size()) {
                while (this.styleStack.size() - 1 >= index) {
                    m257452k();
                }
            } else {
                throw new IllegalStateException((index + " should be less than " + this.styleStack.size()).toString());
            }
        }

        /* renamed from: m */
        public final int m257454m(@NotNull AbstractC81410i link) {
            MutableRange<? extends Object> mutableRange = new MutableRange<>(link, this.text.length(), 0, null, 12, null);
            this.styleStack.add(mutableRange);
            this.annotations.add(mutableRange);
            return this.styleStack.size() - 1;
        }

        /* renamed from: n */
        public final int m257455n(@NotNull String tag, @NotNull String annotation) {
            MutableRange<? extends Object> mutableRange = new MutableRange<>(annotation, this.text.length(), 0, tag, 4, null);
            this.styleStack.add(mutableRange);
            this.annotations.add(mutableRange);
            return this.styleStack.size() - 1;
        }

        /* renamed from: o */
        public final int m257456o(@NotNull SpanStyle style) {
            MutableRange<SpanStyle> mutableRange = new MutableRange<>(style, this.text.length(), 0, null, 12, null);
            this.styleStack.add(mutableRange);
            this.spanStyles.add(mutableRange);
            return this.styleStack.size() - 1;
        }

        @Deprecated
        /* renamed from: p */
        public final int m257457p(@NotNull UrlAnnotation urlAnnotation) {
            MutableRange<? extends Object> mutableRange = new MutableRange<>(urlAnnotation, this.text.length(), 0, null, 12, null);
            this.styleStack.add(mutableRange);
            this.annotations.add(mutableRange);
            return this.styleStack.size() - 1;
        }

        @NotNull
        /* renamed from: q */
        public final C81400d m257458q() {
            String string = this.text.toString();
            List<MutableRange<SpanStyle>> list = this.spanStyles;
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i14 = 0; i14 < size; i14++) {
                arrayList.add(list.get(i14).m257460b(this.text.length()));
            }
            if (arrayList.isEmpty()) {
                arrayList = null;
            }
            List<MutableRange<ParagraphStyle>> list2 = this.paragraphStyles;
            ArrayList arrayList2 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i15 = 0; i15 < size2; i15++) {
                arrayList2.add(list2.get(i15).m257460b(this.text.length()));
            }
            if (arrayList2.isEmpty()) {
                arrayList2 = null;
            }
            List<MutableRange<? extends Object>> list3 = this.annotations;
            ArrayList arrayList3 = new ArrayList(list3.size());
            int size3 = list3.size();
            for (int i16 = 0; i16 < size3; i16++) {
                arrayList3.add(list3.get(i16).m257460b(this.text.length()));
            }
            return new C81400d(string, arrayList, arrayList2, arrayList3.isEmpty() ? null : arrayList3);
        }

        /* compiled from: AnnotatedString.kt */
        @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0082\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B+\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\b\b\u0002\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u001b\u001a\u0004\b\u001c\u0010\u0012R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\u0012\"\u0004\b\u0017\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0010¨\u0006#"}, m122960d2 = {"Lx1/d$a$a;", "T", "", "item", "", "start", "end", "", "tag", "<init>", "(Ljava/lang/Object;IILjava/lang/String;)V", "defaultEnd", "Lx1/d$c;", "b", "(I)Lx1/d$c;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Object;", "getItem", "()Ljava/lang/Object;", "I", "getStart", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getEnd", "(I)V", "d", "Ljava/lang/String;", "getTag", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: x1.d$a$a, reason: collision with other inner class name and from toString */
        public static final /* data */ class MutableRange<T> {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            public final T item;

            /* renamed from: b, reason: from kotlin metadata and from toString */
            public final int start;

            /* renamed from: c, reason: from kotlin metadata and from toString */
            public int end;

            /* renamed from: d, reason: from kotlin metadata and from toString */
            @NotNull
            public final String tag;

            public MutableRange(T t14, int i14, int i15, @NotNull String str) {
                this.item = t14;
                this.start = i14;
                this.end = i15;
                this.tag = str;
            }

            /* renamed from: a */
            public final void m257459a(int i14) {
                this.end = i14;
            }

            @NotNull
            /* renamed from: b */
            public final Range<T> m257460b(int defaultEnd) {
                int i14 = this.end;
                if (i14 != Integer.MIN_VALUE) {
                    defaultEnd = i14;
                }
                if (defaultEnd != Integer.MIN_VALUE) {
                    return new Range<>(this.item, this.start, defaultEnd, this.tag);
                }
                throw new IllegalStateException("Item.end should be set first");
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof MutableRange)) {
                    return false;
                }
                MutableRange mutableRange = (MutableRange) other;
                return Intrinsics.m123810e(this.item, mutableRange.item) && this.start == mutableRange.start && this.end == mutableRange.end && Intrinsics.m123810e(this.tag, mutableRange.tag);
            }

            public int hashCode() {
                T t14 = this.item;
                return ((((((t14 == null ? 0 : t14.hashCode()) * 31) + Integer.hashCode(this.start)) * 31) + Integer.hashCode(this.end)) * 31) + this.tag.hashCode();
            }

            @NotNull
            public String toString() {
                return "MutableRange(item=" + this.item + ", start=" + this.start + ", end=" + this.end + ", tag=" + this.tag + ')';
            }

            public /* synthetic */ MutableRange(Object obj, int i14, int i15, String str, int i16, DefaultConstructorMarker defaultConstructorMarker) {
                this(obj, i14, (i16 & 4) != 0 ? Integer.MIN_VALUE : i15, (i16 & 8) != 0 ? "" : str);
            }
        }

        public /* synthetic */ a(int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
            this((i15 & 1) != 0 ? 16 : i14);
        }

        public a(@NotNull String str) {
            this(0, 1, null);
            m257448g(str);
        }

        public a(@NotNull C81400d c81400d) {
            this(0, 1, null);
            m257449h(c81400d);
        }
    }

    public /* synthetic */ C81400d(String str, List list, List list2, List list3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : list, (i14 & 4) != 0 ? null : list2, (i14 & 8) != 0 ? null : list3);
    }

    public /* synthetic */ C81400d(String str, List list, List list2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? C41063f.m123527n() : list, (i14 & 4) != 0 ? C41063f.m123527n() : list2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C81400d(@NotNull String str, @NotNull List<Range<SpanStyle>> list, @NotNull List<Range<ParagraphStyle>> list2) {
        List<Range<SpanStyle>> list3 = list;
        List<Range<ParagraphStyle>> list4 = list2;
        this(str, list3.isEmpty() ? null : list3, list4.isEmpty() ? null : list4, null);
    }
}
