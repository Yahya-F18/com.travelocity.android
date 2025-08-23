package kotlin;

import android.content.Context;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.tokens.C18522g;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.p063eg.shareduicomponents.communicationcenter.C9130R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AddAttachmentMenu.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B5\b\u0002\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fR#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001b¨\u0006\u001c"}, m122960d2 = {"Lis1/b0;", "", "Lkotlin/Function1;", "Landroid/content/Context;", "", "isSupported", "", PillElement.JSON_PROPERTY_LABEL, "Lkotlin/Function0;", "Lh1/c;", "getIcon", "<init>", "(Ljava/lang/String;ILkotlin/jvm/functions/Function1;ILkotlin/jvm/functions/Function2;)V", "d", "Lkotlin/jvm/functions/Function1;", "u", "()Lkotlin/jvm/functions/Function1;", "e", "I", "t", "()I", PhoneLaunchActivity.TAG, "Lkotlin/jvm/functions/Function2;", "s", "()Lkotlin/jvm/functions/Function2;", "g", "h", "i", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: is1.b0 */
/* loaded from: classes18.dex */
public final class EnumC35467b0 {

    /* renamed from: g */
    public static final EnumC35467b0 f135519g = new EnumC35467b0("GALLERY", 0, new Function1() { // from class: is1.y
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return Boolean.valueOf(EnumC35467b0.m105953m((Context) obj));
        }
    }, C9130R.string.conversation_add_attachment_gallery_text, new Function2<InterfaceC3048a, Integer, AbstractC31158c>() { // from class: is1.b0.a
        /* renamed from: a */
        public final AbstractC31158c m105960a(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(174491541);
            if (C3049b.m12463J()) {
                C3049b.m12472S(174491541, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.attachments.AttachmentMenuItem.<anonymous> (AddAttachmentMenu.kt:100)");
            }
            AbstractC31158c abstractC31158cM48540I = C18522g.f60324a.m48540I(interfaceC3048a, C18522g.f60325b);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return abstractC31158cM48540I;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ AbstractC31158c invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            return m105960a(interfaceC3048a, num.intValue());
        }
    });

    /* renamed from: h */
    public static final EnumC35467b0 f135520h = new EnumC35467b0("CAMERA", 1, new Function1() { // from class: is1.z
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return Boolean.valueOf(EnumC35467b0.m105954p((Context) obj));
        }
    }, C9130R.string.conversation_add_attachment_camera_text, new Function2<InterfaceC3048a, Integer, AbstractC31158c>() { // from class: is1.b0.b
        /* renamed from: a */
        public final AbstractC31158c m105961a(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-1982191734);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1982191734, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.attachments.AttachmentMenuItem.<anonymous> (AddAttachmentMenu.kt:107)");
            }
            AbstractC31158c abstractC31158cM48564l = C18522g.f60324a.m48564l(interfaceC3048a, C18522g.f60325b);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return abstractC31158cM48564l;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ AbstractC31158c invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            return m105961a(interfaceC3048a, num.intValue());
        }
    });

    /* renamed from: i */
    public static final EnumC35467b0 f135521i = new EnumC35467b0("FILES", 2, new Function1() { // from class: is1.a0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return Boolean.valueOf(EnumC35467b0.m105955q((Context) obj));
        }
    }, C9130R.string.conversation_add_attachment_documents_text, new Function2<InterfaceC3048a, Integer, AbstractC31158c>() { // from class: is1.b0.c
        /* renamed from: a */
        public final AbstractC31158c m105962a(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(2076702522);
            if (C3049b.m12463J()) {
                C3049b.m12472S(2076702522, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.attachments.AttachmentMenuItem.<anonymous> (AddAttachmentMenu.kt:112)");
            }
            AbstractC31158c abstractC31158cM48561i = C18522g.f60324a.m48561i(interfaceC3048a, C18522g.f60325b);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return abstractC31158cM48561i;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ AbstractC31158c invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            return m105962a(interfaceC3048a, num.intValue());
        }
    });

    /* renamed from: j */
    public static final /* synthetic */ EnumC35467b0[] f135522j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f135523k;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function1<Context, Boolean> isSupported;

    /* renamed from: e, reason: from kotlin metadata */
    public final int label;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Function2<InterfaceC3048a, Integer, AbstractC31158c> getIcon;

    static {
        EnumC35467b0[] enumC35467b0ArrM105952l = m105952l();
        f135522j = enumC35467b0ArrM105952l;
        f135523k = EnumEntriesKt.m123683a(enumC35467b0ArrM105952l);
    }

    public EnumC35467b0(String str, int i14, Function1 function1, int i15, Function2 function2) {
        this.isSupported = function1;
        this.label = i15;
        this.getIcon = function2;
    }

    /* renamed from: l */
    public static final /* synthetic */ EnumC35467b0[] m105952l() {
        return new EnumC35467b0[]{f135519g, f135520h, f135521i};
    }

    /* renamed from: m */
    public static final boolean m105953m(Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return true;
    }

    /* renamed from: p */
    public static final boolean m105954p(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getPackageManager().hasSystemFeature("android.hardware.camera.any");
    }

    /* renamed from: q */
    public static final boolean m105955q(Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return true;
    }

    @NotNull
    /* renamed from: r */
    public static EnumEntries<EnumC35467b0> m105956r() {
        return f135523k;
    }

    public static EnumC35467b0 valueOf(String str) {
        return (EnumC35467b0) Enum.valueOf(EnumC35467b0.class, str);
    }

    public static EnumC35467b0[] values() {
        return (EnumC35467b0[]) f135522j.clone();
    }

    @NotNull
    /* renamed from: s */
    public final Function2<InterfaceC3048a, Integer, AbstractC31158c> m105957s() {
        return this.getIcon;
    }

    /* renamed from: t, reason: from getter */
    public final int getLabel() {
        return this.label;
    }

    @NotNull
    /* renamed from: u */
    public final Function1<Context, Boolean> m105959u() {
        return this.isSupported;
    }
}
