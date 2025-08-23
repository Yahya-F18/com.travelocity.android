package androidx.compose.p019ui.platform;

import android.content.ClipData;
import android.content.ClipDescription;
import android.text.Annotation;
import android.text.SpannableString;
import android.text.Spanned;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p724x1.C81400d;
import p724x1.SpanStyle;

/* compiled from: AndroidClipboardManager.android.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\n\u001a\u0004\u0018\u00010\t*\u0004\u0018\u00010\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\f\u001a\u00020\b*\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\r*\n\u0010\u000f\"\u00020\u000e2\u00020\u000e¨\u0006\u0010"}, m122960d2 = {"Landroid/content/ClipData;", "Landroidx/compose/ui/platform/y0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/content/ClipData;)Landroidx/compose/ui/platform/y0;", "Landroid/content/ClipDescription;", "Landroidx/compose/ui/platform/z0;", "d", "(Landroid/content/ClipDescription;)Landroidx/compose/ui/platform/z0;", "", "Lx1/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/CharSequence;)Lx1/d;", "b", "(Lx1/d;)Ljava/lang/CharSequence;", "Landroid/content/ClipboardManager;", "NativeClipboard", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.platform.k */
/* loaded from: classes.dex */
public final class C3486k {
    /* renamed from: a */
    public static final C81400d m15098a(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        if (!(charSequence instanceof Spanned)) {
            return new C81400d(charSequence.toString(), null, null, 6, null);
        }
        Spanned spanned = (Spanned) charSequence;
        int i14 = 0;
        Annotation[] annotationArr = (Annotation[]) spanned.getSpans(0, charSequence.length(), Annotation.class);
        ArrayList arrayList = new ArrayList();
        int iM123251d0 = ArraysKt___ArraysKt.m123251d0(annotationArr);
        if (iM123251d0 >= 0) {
            while (true) {
                Annotation annotation = annotationArr[i14];
                if (Intrinsics.m123810e(annotation.getKey(), "androidx.compose.text.SpanStyle")) {
                    arrayList.add(new C81400d.Range(new C3453d1(annotation.getValue()).m14980k(), spanned.getSpanStart(annotation), spanned.getSpanEnd(annotation)));
                }
                if (i14 == iM123251d0) {
                    break;
                }
                i14++;
            }
        }
        return new C81400d(charSequence.toString(), arrayList, null, 4, null);
    }

    @NotNull
    /* renamed from: b */
    public static final CharSequence m15099b(@NotNull C81400d c81400d) {
        if (c81400d.m257429g().isEmpty()) {
            return c81400d.getText();
        }
        SpannableString spannableString = new SpannableString(c81400d.getText());
        C3483j1 c3483j1 = new C3483j1();
        List<C81400d.Range<SpanStyle>> listM257429g = c81400d.m257429g();
        int size = listM257429g.size();
        for (int i14 = 0; i14 < size; i14++) {
            C81400d.Range<SpanStyle> range = listM257429g.get(i14);
            SpanStyle spanStyleM257462a = range.m257462a();
            int start = range.getStart();
            int end = range.getEnd();
            c3483j1.m15091q();
            c3483j1.m15083i(spanStyleM257462a);
            spannableString.setSpan(new Annotation("androidx.compose.text.SpanStyle", c3483j1.m15090p()), start, end, 33);
        }
        return spannableString;
    }

    @NotNull
    /* renamed from: c */
    public static final C3550y0 m15100c(@NotNull ClipData clipData) {
        return new C3550y0(clipData);
    }

    @NotNull
    /* renamed from: d */
    public static final C3554z0 m15101d(@NotNull ClipDescription clipDescription) {
        return new C3554z0(clipDescription);
    }
}
