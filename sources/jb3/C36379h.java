package jb3;

import android.text.Layout;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p423m3.ViewTreeObserverOnPreDrawListenerC46062m0;

/* compiled from: TextViewExtensions.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u0007*\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ/\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljb3/h;", "", "<init>", "()V", "Landroid/widget/TextView;", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "d", "(Landroid/widget/TextView;Ljava/lang/CharSequence;)V", "Landroid/widget/ImageView;", IconElement.JSON_PROPERTY_ICON, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/widget/TextView;Landroid/widget/ImageView;)V", "", "lineCount", "", "lineHeightWithoutExtra", "iconHeight", "textHeight", "b", "(IFII)F", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jb3.h */
/* loaded from: classes7.dex */
public final class C36379h {

    /* renamed from: a */
    @NotNull
    public static final C36379h f139664a = new C36379h();

    /* compiled from: View.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "run", "()V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: jb3.h$a */
    public static final class a implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ View f139665d;

        /* renamed from: e */
        public final /* synthetic */ TextView f139666e;

        /* renamed from: f */
        public final /* synthetic */ ImageView f139667f;

        public a(View view, TextView textView, ImageView imageView) {
            this.f139665d = view;
            this.f139666e = textView;
            this.f139667f = imageView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Layout layout = this.f139666e.getLayout();
            int lineCount = layout != null ? layout.getLineCount() : 1;
            int height = this.f139666e.getHeight() / lineCount;
            ViewGroup.LayoutParams layoutParams = this.f139667f.getLayoutParams();
            int height2 = layoutParams != null ? layoutParams.height : this.f139667f.getHeight();
            this.f139667f.setTranslationY(C36379h.f139664a.m108778b(lineCount, (r1 / 2) - (this.f139666e.getLineSpacingExtra() / 2), height2, Integer.min(height, this.f139666e.getLineHeight())));
        }
    }

    /* renamed from: b */
    public final float m108778b(int lineCount, float lineHeightWithoutExtra, int iconHeight, int textHeight) {
        float f14 = (textHeight - iconHeight) / 2;
        if (lineCount > 1) {
            float f15 = iconHeight;
            if (lineHeightWithoutExtra > f15) {
                return lineHeightWithoutExtra - f15;
            }
            if (textHeight <= iconHeight) {
                return 0.0f;
            }
        } else if (lineCount != 1 || textHeight <= iconHeight) {
            return 0.0f;
        }
        return f14;
    }

    /* renamed from: c */
    public final void m108779c(@NotNull TextView textView, @NotNull ImageView icon) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(icon, "icon");
        CharSequence text = textView.getText();
        if (text == null || text.length() == 0 || textView.getVisibility() != 0) {
            return;
        }
        ViewTreeObserverOnPreDrawListenerC46062m0.m145328a(textView, new a(textView, textView, icon));
    }

    /* renamed from: d */
    public final void m108780d(@NotNull TextView textView, CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setText(charSequence);
        textView.setVisibility(charSequence == null || charSequence.length() == 0 ? 8 : 0);
    }
}
