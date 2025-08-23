package androidx.compose.foundation.draganddrop;

import android.graphics.Picture;
import androidx.compose.p019ui.draw.C3079g;
import androidx.compose.p019ui.draw.C3083k;
import androidx.compose.p019ui.graphics.C3157c;
import androidx.compose.p019ui.graphics.InterfaceC3162d0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21067m;
import p226f1.InterfaceC26241c;
import p226f1.InterfaceC26242d;
import p226f1.InterfaceC26244f;
import p257g1.C28691c;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;

/* compiled from: AndroidDragAndDropSource.android.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Landroidx/compose/foundation/draganddrop/a;", "", "<init>", "()V", "Lf1/f;", "drawScope", "", "b", "(Lf1/f;)V", "Landroidx/compose/ui/draw/g;", "scope", "Landroidx/compose/ui/draw/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/draw/g;)Landroidx/compose/ui/draw/k;", "Landroid/graphics/Picture;", "Landroid/graphics/Picture;", "cachedPicture", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.draganddrop.a */
/* loaded from: classes.dex */
public final class C1877a {

    /* renamed from: a, reason: from kotlin metadata */
    public Picture cachedPicture;

    /* compiled from: AndroidDragAndDropSource.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/c;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lf1/c;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.draganddrop.a$a */
    public static final class a extends Lambda implements Function1<InterfaceC26241c, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Picture f9151d;

        /* renamed from: e */
        public final /* synthetic */ int f9152e;

        /* renamed from: f */
        public final /* synthetic */ int f9153f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Picture picture, int i14, int i15) {
            super(1);
            this.f9151d = picture;
            this.f9152e = i14;
            this.f9153f = i15;
        }

        /* renamed from: a */
        public final void m6749a(@NotNull InterfaceC26241c interfaceC26241c) {
            InterfaceC3162d0 interfaceC3162d0M13231b = C3157c.m13231b(this.f9151d.beginRecording(this.f9152e, this.f9153f));
            EnumC42771t layoutDirection = interfaceC26241c.getLayoutDirection();
            long jMo77893d = interfaceC26241c.mo77893d();
            InterfaceC42755d density = interfaceC26241c.getDrawContext().getDensity();
            EnumC42771t layoutDirection2 = interfaceC26241c.getDrawContext().getLayoutDirection();
            InterfaceC3162d0 interfaceC3162d0Mo77857b = interfaceC26241c.getDrawContext().mo77857b();
            long jMo77859d = interfaceC26241c.getDrawContext().mo77859d();
            C28691c graphicsLayer = interfaceC26241c.getDrawContext().getGraphicsLayer();
            InterfaceC26242d drawContext = interfaceC26241c.getDrawContext();
            drawContext.mo77858c(interfaceC26241c);
            drawContext.mo77856a(layoutDirection);
            drawContext.mo77864i(interfaceC3162d0M13231b);
            drawContext.mo77860e(jMo77893d);
            drawContext.mo77863h(null);
            interfaceC3162d0M13231b.mo13211v();
            try {
                interfaceC26241c.mo77875z0();
                interfaceC3162d0M13231b.mo13207n();
                InterfaceC26242d drawContext2 = interfaceC26241c.getDrawContext();
                drawContext2.mo77858c(density);
                drawContext2.mo77856a(layoutDirection2);
                drawContext2.mo77864i(interfaceC3162d0Mo77857b);
                drawContext2.mo77860e(jMo77859d);
                drawContext2.mo77863h(graphicsLayer);
                this.f9151d.endRecording();
                C3157c.m13233d(interfaceC26241c.getDrawContext().mo77857b()).drawPicture(this.f9151d);
            } catch (Throwable th4) {
                interfaceC3162d0M13231b.mo13207n();
                InterfaceC26242d drawContext3 = interfaceC26241c.getDrawContext();
                drawContext3.mo77858c(density);
                drawContext3.mo77856a(layoutDirection2);
                drawContext3.mo77864i(interfaceC3162d0Mo77857b);
                drawContext3.mo77860e(jMo77859d);
                drawContext3.mo77863h(graphicsLayer);
                throw th4;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26241c interfaceC26241c) {
            m6749a(interfaceC26241c);
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final C3083k m6747a(@NotNull C3079g scope) {
        Picture picture = new Picture();
        this.cachedPicture = picture;
        return scope.m12841r(new a(picture, (int) C21067m.m61968i(scope.m12840d()), (int) C21067m.m61966g(scope.m12840d())));
    }

    /* renamed from: b */
    public final void m6748b(@NotNull InterfaceC26244f drawScope) {
        Picture picture = this.cachedPicture;
        if (picture == null) {
            throw new IllegalArgumentException("No cached drag shadow. Check if Modifier.cacheDragShadow(painter) was called.");
        }
        C3157c.m13233d(drawScope.getDrawContext().mo77857b()).drawPicture(picture);
    }
}
