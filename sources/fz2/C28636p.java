package fz2;

import android.text.SpannableString;
import android.text.style.URLSpan;
import android.text.util.Linkify;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import fz2.C28636p;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SpannableLinks.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001c\u001dB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ1\u0010\u000f\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0015\u001a\f\u0012\b\u0012\u00060\u0012R\u00020\u00000\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001e"}, m122960d2 = {"Lfz2/p;", "Landroid/text/SpannableString;", "", "source", "<init>", "(Ljava/lang/CharSequence;)V", "", "what", "", "removeSpan", "(Ljava/lang/Object;)V", "", "start", "end", "flags", "setSpan", "(Ljava/lang/Object;III)V", "", "Lfz2/p$b;", "d", "Ljava/util/List;", "spanList", "", "Lfz2/l;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "linkInfos", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fz2.p */
/* loaded from: classes2.dex */
public final class C28636p extends SpannableString {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f106294f = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<b> spanList;

    /* compiled from: SpannableLinks.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lfz2/p$a;", "", "<init>", "()V", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "Lfz2/l;", "b", "(Ljava/lang/String;)Ljava/util/List;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fz2.p$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: c */
        public static final URLSpan m85294c(String str) {
            Intrinsics.checkNotNullParameter(str, "str");
            return new URLSpan(str);
        }

        @NotNull
        /* renamed from: b */
        public final List<LinkInfo> m85295b(@NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            C28636p c28636p = new C28636p(text);
            Linkify.addLinks(c28636p, 15, (Function<String, URLSpan>) new Function() { // from class: fz2.o
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return C28636p.Companion.m85294c((String) obj);
                }
            });
            return c28636p.m85292c();
        }

        public Companion() {
        }
    }

    /* compiled from: SpannableLinks.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0082\u0004\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0019\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\n\u0010\r\u001a\u0004\b\b\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lfz2/p$b;", "", "what", "", "start", "end", "<init>", "(Lfz2/p;Ljava/lang/Object;II)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/Object;", "b", "I", "()I", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fz2.p$b */
    public final class b {

        /* renamed from: a, reason: from kotlin metadata */
        public final Object what;

        /* renamed from: b, reason: from kotlin metadata */
        public final int start;

        /* renamed from: c, reason: from kotlin metadata */
        public final int end;

        public b(Object obj, int i14, int i15) {
            this.what = obj;
            this.start = i14;
            this.end = i15;
        }

        /* renamed from: a, reason: from getter */
        public final int getEnd() {
            return this.end;
        }

        /* renamed from: b, reason: from getter */
        public final int getStart() {
            return this.start;
        }

        /* renamed from: c, reason: from getter */
        public final Object getWhat() {
            return this.what;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C28636p(@NotNull CharSequence source) {
        super(source);
        Intrinsics.checkNotNullParameter(source, "source");
        this.spanList = new ArrayList();
    }

    /* renamed from: d */
    public static final boolean m85291d(Object obj, b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.m123810e(it.getWhat(), obj);
    }

    /* renamed from: c */
    public final List<LinkInfo> m85292c() {
        List<b> list = this.spanList;
        ArrayList<b> arrayList = new ArrayList();
        for (Object obj : list) {
            if (((b) obj).getWhat() instanceof URLSpan) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        for (b bVar : arrayList) {
            Object what = bVar.getWhat();
            Intrinsics.m123813h(what, "null cannot be cast to non-null type android.text.style.URLSpan");
            String url = ((URLSpan) what).getURL();
            Intrinsics.checkNotNullExpressionValue(url, "getURL(...)");
            arrayList2.add(new LinkInfo(url, bVar.getStart(), bVar.getEnd()));
        }
        return arrayList2;
    }

    @Override // android.text.SpannableString, android.text.Spannable
    public void removeSpan(final Object what) {
        super.removeSpan(what);
        C41068k.m123551L(this.spanList, new Function1() { // from class: fz2.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C28636p.m85291d(what, (C28636p.b) obj));
            }
        });
    }

    @Override // android.text.SpannableString, android.text.Spannable
    public void setSpan(Object what, int start, int end, int flags) {
        super.setSpan(what, start, end, flags);
        this.spanList.add(new b(what, start, end));
    }
}
