package p607t1;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.util.TypedValue;
import androidx.compose.p019ui.graphics.InterfaceC3155b1;
import androidx.compose.p019ui.graphics.painter.BitmapPainter;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.res.ResourceResolutionException;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.xmlpull.v1.XmlPullParserException;
import p275h1.AbstractC31158c;
import p306i1.C33471b;
import p306i1.C33481l;
import p332j1.C35910c;
import p607t1.C71325d;

/* compiled from: PainterResources.android.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a3\u0010\u000b\u001a\u00020\n2\n\u0010\u0007\u001a\u00060\u0005R\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"", "id", "Lh1/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ILandroidx/compose/runtime/a;I)Lh1/c;", "Landroid/content/res/Resources$Theme;", "Landroid/content/res/Resources;", "theme", "res", "changingConfigurations", "Li1/b;", "b", "(Landroid/content/res/Resources$Theme;Landroid/content/res/Resources;IILandroidx/compose/runtime/a;I)Li1/b;", "", "path", "Landroidx/compose/ui/graphics/b1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/CharSequence;Landroid/content/res/Resources;I)Landroidx/compose/ui/graphics/b1;", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: t1.e */
/* loaded from: classes.dex */
public final class C71326e {
    /* renamed from: a */
    public static final InterfaceC3155b1 m223047a(CharSequence charSequence, Resources resources, int i14) {
        try {
            return C71324c.m223040a(InterfaceC3155b1.INSTANCE, resources, i14);
        } catch (Exception e14) {
            throw new ResourceResolutionException("Error attempting to load resource: " + ((Object) charSequence), e14);
        }
    }

    /* renamed from: b */
    public static final C33471b m223048b(Resources.Theme theme, Resources resources, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws XmlPullParserException, Resources.NotFoundException, IOException, IllegalArgumentException {
        if (C3049b.m12463J()) {
            C3049b.m12472S(21855625, i16, -1, "androidx.compose.ui.res.loadVectorResource (PainterResources.android.kt:91)");
        }
        C71325d c71325d = (C71325d) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14821h());
        C71325d.Key key = new C71325d.Key(theme, i14);
        C71325d.ImageVectorEntry imageVectorEntryM223042b = c71325d.m223042b(key);
        if (imageVectorEntryM223042b == null) {
            XmlResourceParser xml = resources.getXml(i14);
            if (!Intrinsics.m123810e(C35910c.m107402j(xml).getName(), "vector")) {
                throw new IllegalArgumentException("Only VectorDrawables and rasterized asset types are supported ex. PNG, JPG, WEBP");
            }
            imageVectorEntryM223042b = C71331j.m223059a(theme, resources, xml, i15);
            c71325d.m223044d(key, imageVectorEntryM223042b);
        }
        C33471b imageVector = imageVectorEntryM223042b.getImageVector();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return imageVector;
    }

    @NotNull
    /* renamed from: c */
    public static final AbstractC31158c m223049c(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        AbstractC31158c abstractC31158cM99352g;
        if (C3049b.m12463J()) {
            C3049b.m12472S(473971343, i15, -1, "androidx.compose.ui.res.painterResource (PainterResources.android.kt:57)");
        }
        Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f());
        Resources resources = context.getResources();
        TypedValue typedValueM223054b = ((C71328g) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14822i())).m223054b(resources, i14);
        CharSequence charSequence = typedValueM223054b.string;
        boolean z14 = true;
        if (charSequence == null || !StringsKt.m130313a0(charSequence, ".xml", false, 2, null)) {
            interfaceC3048a.mo12271u(-802884675);
            Object theme = context.getTheme();
            boolean zMo12268t = interfaceC3048a.mo12268t(charSequence);
            if ((((i15 & 14) ^ 6) <= 4 || !interfaceC3048a.mo12283y(i14)) && (i15 & 6) != 4) {
                z14 = false;
            }
            boolean zMo12268t2 = interfaceC3048a.mo12268t(theme) | zMo12268t | z14;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = m223047a(charSequence, resources, i14);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            BitmapPainter bitmapPainter = new BitmapPainter((InterfaceC3155b1) objMo12199O, 0L, 0L, 6, null);
            interfaceC3048a.mo12262r();
            abstractC31158cM99352g = bitmapPainter;
        } else {
            interfaceC3048a.mo12271u(-803040357);
            abstractC31158cM99352g = C33481l.m99352g(m223048b(context.getTheme(), resources, i14, typedValueM223054b.changingConfigurations, interfaceC3048a, (i15 << 6) & 896), interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return abstractC31158cM99352g;
    }
}
