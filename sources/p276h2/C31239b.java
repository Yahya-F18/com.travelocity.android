package p276h2;

import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import androidx.compose.p019ui.graphics.AbstractC3156b2;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53493s2;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21067m;
import p227f2.C26272j;

/* compiled from: ShaderBrushSpan.android.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R1\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00168F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006$"}, m122960d2 = {"Lh2/b;", "Landroid/text/style/CharacterStyle;", "Landroid/text/style/UpdateAppearance;", "Landroidx/compose/ui/graphics/b2;", "shaderBrush", "", "alpha", "<init>", "(Landroidx/compose/ui/graphics/b2;F)V", "Landroid/text/TextPaint;", "textPaint", "", "updateDrawState", "(Landroid/text/TextPaint;)V", "d", "Landroidx/compose/ui/graphics/b2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroidx/compose/ui/graphics/b2;", "e", "F", "getAlpha", "()F", "Ld1/m;", "<set-?>", PhoneLaunchActivity.TAG, "Ln0/i1;", "b", "()J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(J)V", "size", "Ln0/d3;", "Landroid/graphics/Shader;", "g", "Ln0/d3;", "shaderState", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: h2.b */
/* loaded from: classes.dex */
public final class C31239b extends CharacterStyle implements UpdateAppearance {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AbstractC3156b2 shaderBrush;

    /* renamed from: e, reason: from kotlin metadata */
    public final float alpha;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 size = C53513x2.m167685f(C21067m.m61962c(C21067m.INSTANCE.m61974a()), null, 2, null);

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3<Shader> shaderState = C53493s2.m167617d(new a());

    /* compiled from: ShaderBrushSpan.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "g", "()Landroid/graphics/Shader;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: h2.b$a */
    public static final class a extends Lambda implements Function0<Shader> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Shader invoke() {
            if (C31239b.this.m93143b() == 9205357640488583168L || C21067m.m61970k(C31239b.this.m93143b())) {
                return null;
            }
            return C31239b.this.getShaderBrush().mo13140b(C31239b.this.m93143b());
        }
    }

    public C31239b(@NotNull AbstractC3156b2 abstractC3156b2, float f14) {
        this.shaderBrush = abstractC3156b2;
        this.alpha = f14;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AbstractC3156b2 getShaderBrush() {
        return this.shaderBrush;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final long m93143b() {
        return ((C21067m) this.size.getValue()).getPackedValue();
    }

    /* renamed from: c */
    public final void m93144c(long j14) {
        this.size.setValue(C21067m.m61962c(j14));
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(@NotNull TextPaint textPaint) {
        C26272j.m78013a(textPaint, this.alpha);
        textPaint.setShader(this.shaderState.getValue());
    }
}
