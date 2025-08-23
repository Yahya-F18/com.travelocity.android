package p501p1;

import androidx.compose.p019ui.graphics.C3152a2;
import androidx.compose.p019ui.graphics.InterfaceC3162d0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p165d1.MutableRect;
import p257g1.C28691c;

/* compiled from: OwnedLayer.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b`\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H&ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\fH&ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH&ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u000eJ!\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H&¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H&¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0004H&¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u0004H&¢\u0006\u0004\b\u001b\u0010\u0019J\"\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\tH&ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\tH&¢\u0006\u0004\b\"\u0010#JW\u0010*\u001a\u00020\u000428\u0010'\u001a4\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b(\u0013\u0012\u0015\u0012\u0013\u0018\u00010\u0014¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00040$2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00040(H&¢\u0006\u0004\b*\u0010+J\u001a\u0010.\u001a\u00020\u00042\u0006\u0010-\u001a\u00020,H&ø\u0001\u0000¢\u0006\u0004\b.\u0010/J\u001a\u00100\u001a\u00020\u00042\u0006\u0010-\u001a\u00020,H&ø\u0001\u0000¢\u0006\u0004\b0\u0010/ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u00061À\u0006\u0001"}, m122960d2 = {"Lp1/w0;", "", "Landroidx/compose/ui/graphics/a2;", "scope", "", "h", "(Landroidx/compose/ui/graphics/a2;)V", "Ld1/g;", "position", "", "g", "(J)Z", "Ll2/n;", "j", "(J)V", "Ll2/r;", "size", PhoneLaunchActivity.TAG, "Landroidx/compose/ui/graphics/d0;", "canvas", "Lg1/c;", "parentLayer", "b", "(Landroidx/compose/ui/graphics/d0;Lg1/c;)V", "k", "()V", "invalidate", "destroy", "point", "inverse", "e", "(JZ)J", "Ld1/e;", "rect", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ld1/e;Z)V", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "drawBlock", "Lkotlin/Function0;", "invalidateParentLayer", "d", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/graphics/f1;", "matrix", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "([F)V", "i", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: p1.w0 */
/* loaded from: classes.dex */
public interface InterfaceC59307w0 {
    /* renamed from: a */
    void mo14855a(@NotNull MutableRect rect, boolean inverse);

    /* renamed from: b */
    void mo14856b(@NotNull InterfaceC3162d0 canvas, C28691c parentLayer);

    /* renamed from: c */
    void mo14857c(@NotNull float[] matrix);

    /* renamed from: d */
    void mo14858d(@NotNull Function2<? super InterfaceC3162d0, ? super C28691c, Unit> drawBlock, @NotNull Function0<Unit> invalidateParentLayer);

    void destroy();

    /* renamed from: e */
    long mo14859e(long point, boolean inverse);

    /* renamed from: f */
    void mo14860f(long size);

    /* renamed from: g */
    boolean mo14861g(long position);

    /* renamed from: h */
    void mo14862h(@NotNull C3152a2 scope);

    /* renamed from: i */
    void mo14863i(@NotNull float[] matrix);

    void invalidate();

    /* renamed from: j */
    void mo14864j(long position);

    /* renamed from: k */
    void mo14865k();
}
