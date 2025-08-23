package nu1;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import gu1.TextFieldResult;
import io.ably.lib.transport.Defaults;
import kotlin.C53493s2;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import lt1.C45278k;
import md0.aa0;
import mu1.AbstractC53213g;
import nu1.InterfaceC56158c;
import org.jetbrains.annotations.NotNull;
import pt1.InterfaceC60959b;
import pt1.InterfaceC60961d;
import sb3.EnumC68191p;
import zt1.AbstractC88545a;
import zt1.C88546b;
import zt1.C88547c;
import zt1.C88548d;

/* compiled from: TextInputFieldState.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b+\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u00002\u00020\u00012\u00020\u0002Bµ\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0011\u0010 \u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020\u0003H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\bH\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u001dH\u0016¢\u0006\u0004\b'\u0010\u001fJ\u000f\u0010(\u001a\u00020\u0003H\u0016¢\u0006\u0004\b(\u0010!J%\u0010,\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020\b2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001d0*H\u0016¢\u0006\u0004\b,\u0010-JÂ\u0001\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0018HÆ\u0001¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b0\u0010!J\u0010\u00102\u001a\u000201HÖ\u0001¢\u0006\u0004\b2\u00103J\u001a\u00106\u001a\u00020\b2\b\u00105\u001a\u0004\u0018\u000104HÖ\u0003¢\u0006\u0004\b6\u00107R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010!R\u001a\u0010\u0005\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b;\u00109\u001a\u0004\b<\u0010!R\u001a\u0010\u0006\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b=\u00109\u001a\u0004\b>\u0010!R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b?\u00109\u001a\u0004\b@\u0010!R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bA\u0010&R\u001a\u0010\n\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bC\u0010B\u001a\u0004\bD\u0010&R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u001a\u0010\r\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bI\u0010B\u001a\u0004\bJ\u0010&R\u001a\u0010\u000f\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b,\u0010K\u001a\u0004\bL\u0010MR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\bN\u00109\u001a\u0004\bO\u0010!R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\bP\u00109\u001a\u0004\bQ\u0010!R\u001a\u0010\u0013\u001a\u00020\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u001a\u0010\u0015\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\bT\u0010V\u001a\u0004\bW\u0010XR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\bE\u0010[R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\bP\u0010^R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b_\u0010]\u001a\u0004\bY\u0010^R\u001a\u0010e\u001a\u00020`8\u0016X\u0096\u0004¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010dR+\u0010k\u001a\u00020\b2\u0006\u0010f\u001a\u00020\b8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bg\u0010F\u001a\u0004\bh\u0010&\"\u0004\bi\u0010jR+\u0010n\u001a\u00020\b2\u0006\u0010f\u001a\u00020\b8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b \u0010F\u001a\u0004\bl\u0010&\"\u0004\bm\u0010jR\u001d\u0010r\u001a\u0004\u0018\u00010o8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b%\u0010p\u001a\u0004\b=\u0010q¨\u0006s"}, m122960d2 = {"Lnu1/b;", "Lnu1/c;", "Lmu1/g;", "", "id", "initialValue", PillElement.JSON_PROPERTY_LABEL, "placeholder", "", "required", "readOnly", "Ln0/i1;", "errorMessage", "enabled", "Lsb3/p;", "inputType", "instructions", "mask", "Lpt1/b;", "constraintHandler", "Lpt1/d;", "fieldValidationHandler", "Lmd0/aa0;", "remoteValidationType", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "trailingIcon", "leadingIcon", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLn0/i1;ZLsb3/p;Ljava/lang/String;Ljava/lang/String;Lpt1/b;Lpt1/d;Lmd0/aa0;Lcom/bex/graphqlmodels/egds/fragment/Icon;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "", "N", "()V", "u", "()Ljava/lang/String;", "newValue", "K", "(Ljava/lang/String;)V", Defaults.ABLY_VERSION_PARAM, "()Z", "resetState", "getValue", "hasFocus", "Lkotlin/Function0;", "onValidationCompleted", "k", "(ZLkotlin/jvm/functions/Function0;)V", "D", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLn0/i1;ZLsb3/p;Ljava/lang/String;Ljava/lang/String;Lpt1/b;Lpt1/d;Lmd0/aa0;Lcom/bex/graphqlmodels/egds/fragment/Icon;Lcom/bex/graphqlmodels/egds/fragment/Icon;)Lnu1/b;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "getId", "d", "H", "e", "getLabel", PhoneLaunchActivity.TAG, "getPlaceholder", "g", "Z", "h", "b", "i", "Ln0/i1;", "getErrorMessage", "()Ln0/i1;", "j", "getEnabled", "Lsb3/p;", "getInputType", "()Lsb3/p;", "l", "getInstructions", "m", "I", "n", "Lpt1/b;", "o", "()Lpt1/b;", "Lpt1/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lpt1/d;", "p", "Lmd0/aa0;", "()Lmd0/aa0;", "q", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "r", "Lgu1/d;", "s", "Lgu1/d;", "J", "()Lgu1/d;", "result", "<set-?>", "t", "F", "L", "(Z)V", "focused", "G", "M", "focusedDirty", "Lzt1/a;", "Ln0/d3;", "()Lzt1/a;", "visualTransformation", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nu1.b, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class TextInputFieldState extends AbstractC53213g implements InterfaceC56158c {

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String initialValue;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String placeholder;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final boolean required;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final boolean readOnly;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC53449i1<String> errorMessage;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final boolean enabled;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC68191p inputType;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final String instructions;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final String mask;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC60959b constraintHandler;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC60961d fieldValidationHandler;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final aa0 remoteValidationType;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public final Icon trailingIcon;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    public final Icon leadingIcon;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final TextFieldResult result;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 focused;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 focusedDirty;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3 visualTransformation;

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ TextInputFieldState(java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, boolean r24, boolean r25, kotlin.InterfaceC53449i1 r26, boolean r27, sb3.EnumC68191p r28, java.lang.String r29, java.lang.String r30, pt1.InterfaceC60959b r31, pt1.InterfaceC60961d r32, md0.aa0 r33, com.bex.graphqlmodels.egds.fragment.Icon r34, com.bex.graphqlmodels.egds.fragment.Icon r35, int r36, kotlin.jvm.internal.DefaultConstructorMarker r37) {
        /*
            r19 = this;
            r0 = r36
            r1 = r0 & 2
            if (r1 == 0) goto Le
            kotlin.jvm.internal.StringCompanionObject r1 = kotlin.jvm.internal.StringCompanionObject.f160334a
            java.lang.String r1 = lt1.C45278k.m142997a(r1)
            r4 = r1
            goto L10
        Le:
            r4 = r21
        L10:
            r1 = r0 & 4
            if (r1 == 0) goto L1c
            kotlin.jvm.internal.StringCompanionObject r1 = kotlin.jvm.internal.StringCompanionObject.f160334a
            java.lang.String r1 = lt1.C45278k.m142997a(r1)
            r5 = r1
            goto L1e
        L1c:
            r5 = r22
        L1e:
            r1 = r0 & 8
            r2 = 0
            if (r1 == 0) goto L25
            r6 = r2
            goto L27
        L25:
            r6 = r23
        L27:
            r1 = r0 & 16
            r3 = 0
            if (r1 == 0) goto L2e
            r7 = r3
            goto L30
        L2e:
            r7 = r24
        L30:
            r1 = r0 & 32
            if (r1 == 0) goto L36
            r8 = r3
            goto L38
        L36:
            r8 = r25
        L38:
            r1 = r0 & 64
            if (r1 == 0) goto L49
            kotlin.jvm.internal.StringCompanionObject r1 = kotlin.jvm.internal.StringCompanionObject.f160334a
            java.lang.String r1 = lt1.C45278k.m142997a(r1)
            r3 = 2
            n0.i1 r1 = kotlin.C53493s2.m167624k(r1, r2, r3, r2)
            r9 = r1
            goto L4b
        L49:
            r9 = r26
        L4b:
            r1 = r0 & 128(0x80, float:1.794E-43)
            if (r1 == 0) goto L52
            r1 = 1
            r10 = r1
            goto L54
        L52:
            r10 = r27
        L54:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L5c
            sb3.p r1 = sb3.EnumC68191p.f272817e
            r11 = r1
            goto L5e
        L5c:
            r11 = r28
        L5e:
            r1 = r0 & 512(0x200, float:7.175E-43)
            if (r1 == 0) goto L64
            r12 = r2
            goto L66
        L64:
            r12 = r29
        L66:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L6c
            r13 = r2
            goto L6e
        L6c:
            r13 = r30
        L6e:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L79
            pt1.j r1 = new pt1.j
            r1.<init>()
            r14 = r1
            goto L7b
        L79:
            r14 = r31
        L7b:
            r1 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r1 == 0) goto L82
            r16 = r2
            goto L84
        L82:
            r16 = r33
        L84:
            r1 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L8b
            r17 = r2
            goto L8d
        L8b:
            r17 = r34
        L8d:
            r1 = 32768(0x8000, float:4.5918E-41)
            r0 = r0 & r1
            if (r0 == 0) goto L9c
            r18 = r2
            r3 = r20
            r15 = r32
            r2 = r19
            goto La4
        L9c:
            r18 = r35
            r2 = r19
            r3 = r20
            r15 = r32
        La4:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: nu1.TextInputFieldState.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, n0.i1, boolean, sb3.p, java.lang.String, java.lang.String, pt1.b, pt1.d, md0.aa0, com.bex.graphqlmodels.egds.fragment.Icon, com.bex.graphqlmodels.egds.fragment.Icon, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    /* renamed from: O */
    public static final AbstractC88545a m175267O(TextInputFieldState textInputFieldState) {
        String mask = textInputFieldState.getMask();
        if (mask != null) {
            return Intrinsics.m123810e(textInputFieldState.getMask(), "#,###,###,###") ? new C88548d(mask) : textInputFieldState.m175271F() ? new C88546b(mask) : new C88547c(mask);
        }
        return null;
    }

    @NotNull
    /* renamed from: B */
    public String m175268B(@NotNull String str) {
        return InterfaceC56158c.a.m175280a(this, str);
    }

    @NotNull
    /* renamed from: C */
    public String m175269C(@NotNull String str) {
        return InterfaceC56158c.a.m175281b(this, str);
    }

    @NotNull
    /* renamed from: D */
    public final TextInputFieldState m175270D(@NotNull String id4, @NotNull String initialValue, @NotNull String label, String placeholder, boolean required, boolean readOnly, @NotNull InterfaceC53449i1<String> errorMessage, boolean enabled, @NotNull EnumC68191p inputType, String instructions, String mask, @NotNull InterfaceC60959b constraintHandler, @NotNull InterfaceC60961d fieldValidationHandler, aa0 remoteValidationType, Icon trailingIcon, Icon leadingIcon) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(initialValue, "initialValue");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(inputType, "inputType");
        Intrinsics.checkNotNullParameter(constraintHandler, "constraintHandler");
        Intrinsics.checkNotNullParameter(fieldValidationHandler, "fieldValidationHandler");
        return new TextInputFieldState(id4, initialValue, label, placeholder, required, readOnly, errorMessage, enabled, inputType, instructions, mask, constraintHandler, fieldValidationHandler, remoteValidationType, trailingIcon, leadingIcon);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: F */
    public boolean m175271F() {
        return ((Boolean) this.focused.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: G */
    public boolean m175272G() {
        return ((Boolean) this.focusedDirty.getValue()).booleanValue();
    }

    @NotNull
    /* renamed from: H, reason: from getter */
    public String getInitialValue() {
        return this.initialValue;
    }

    /* renamed from: I, reason: from getter */
    public String getMask() {
        return this.mask;
    }

    @Override // ku1.InterfaceC42179c
    @NotNull
    /* renamed from: J, reason: from getter */
    public TextFieldResult getResult() {
        return this.result;
    }

    @Override // ku1.InterfaceC42179c
    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public void mo114284f(@NotNull String newValue) {
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        if (Intrinsics.m123810e(newValue, getResult().m91638a().getValue())) {
            return;
        }
        getResult().m91638a().setValue(m175269C(m175268B(newValue)));
    }

    /* renamed from: L */
    public void m175277L(boolean z14) {
        this.focused.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: M */
    public void m175278M(boolean z14) {
        this.focusedDirty.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: N */
    public final void m175279N() {
        InterfaceC53449i1<String> interfaceC53449i1M91638a = getResult().m91638a();
        interfaceC53449i1M91638a.setValue(StringsKt.m130352t1(interfaceC53449i1M91638a.getValue()).toString());
    }

    @Override // mu1.InterfaceC53211e
    @NotNull
    /* renamed from: a, reason: from getter */
    public InterfaceC60961d getFieldValidationHandler() {
        return this.fieldValidationHandler;
    }

    @Override // mu1.InterfaceC53210d
    /* renamed from: b, reason: from getter */
    public boolean getReadOnly() {
        return this.readOnly;
    }

    @Override // mu1.InterfaceC53210d
    /* renamed from: e */
    public AbstractC88545a mo114296e() {
        return (AbstractC88545a) this.visualTransformation.getValue();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextInputFieldState)) {
            return false;
        }
        TextInputFieldState textInputFieldState = (TextInputFieldState) other;
        return Intrinsics.m123810e(this.id, textInputFieldState.id) && Intrinsics.m123810e(this.initialValue, textInputFieldState.initialValue) && Intrinsics.m123810e(this.label, textInputFieldState.label) && Intrinsics.m123810e(this.placeholder, textInputFieldState.placeholder) && this.required == textInputFieldState.required && this.readOnly == textInputFieldState.readOnly && Intrinsics.m123810e(this.errorMessage, textInputFieldState.errorMessage) && this.enabled == textInputFieldState.enabled && this.inputType == textInputFieldState.inputType && Intrinsics.m123810e(this.instructions, textInputFieldState.instructions) && Intrinsics.m123810e(this.mask, textInputFieldState.mask) && Intrinsics.m123810e(this.constraintHandler, textInputFieldState.constraintHandler) && Intrinsics.m123810e(this.fieldValidationHandler, textInputFieldState.fieldValidationHandler) && this.remoteValidationType == textInputFieldState.remoteValidationType && Intrinsics.m123810e(this.trailingIcon, textInputFieldState.trailingIcon) && Intrinsics.m123810e(this.leadingIcon, textInputFieldState.leadingIcon);
    }

    @Override // ku1.InterfaceC42179c
    /* renamed from: g, reason: from getter */
    public boolean getRequired() {
        return this.required;
    }

    @Override // mu1.InterfaceC53210d
    public boolean getEnabled() {
        return this.enabled;
    }

    @Override // ku1.InterfaceC42179c
    @NotNull
    public InterfaceC53449i1<String> getErrorMessage() {
        return this.errorMessage;
    }

    @Override // ku1.InterfaceC42177a
    @NotNull
    public String getId() {
        return this.id;
    }

    @Override // mu1.InterfaceC53210d
    @NotNull
    public EnumC68191p getInputType() {
        return this.inputType;
    }

    @Override // mu1.InterfaceC53210d
    public String getInstructions() {
        return this.instructions;
    }

    @Override // ku1.InterfaceC42179c
    @NotNull
    public String getLabel() {
        return this.label;
    }

    @Override // mu1.InterfaceC53210d
    public String getPlaceholder() {
        return this.placeholder;
    }

    @Override // ku1.InterfaceC42180d
    @NotNull
    public String getValue() {
        return getResult().m91638a().getValue();
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.initialValue.hashCode()) * 31) + this.label.hashCode()) * 31;
        String str = this.placeholder;
        int iHashCode2 = (((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.required)) * 31) + Boolean.hashCode(this.readOnly)) * 31) + this.errorMessage.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31) + this.inputType.hashCode()) * 31;
        String str2 = this.instructions;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.mask;
        int iHashCode4 = (((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.constraintHandler.hashCode()) * 31) + this.fieldValidationHandler.hashCode()) * 31;
        aa0 aa0Var = this.remoteValidationType;
        int iHashCode5 = (iHashCode4 + (aa0Var == null ? 0 : aa0Var.hashCode())) * 31;
        Icon icon = this.trailingIcon;
        int iHashCode6 = (iHashCode5 + (icon == null ? 0 : icon.hashCode())) * 31;
        Icon icon2 = this.leadingIcon;
        return iHashCode6 + (icon2 != null ? icon2.hashCode() : 0);
    }

    @Override // mu1.InterfaceC53209c
    /* renamed from: i, reason: from getter */
    public aa0 getRemoteValidationType() {
        return this.remoteValidationType;
    }

    @Override // mu1.InterfaceC53208b
    /* renamed from: k */
    public void mo114298k(boolean hasFocus, @NotNull Function0<Unit> onValidationCompleted) {
        Intrinsics.checkNotNullParameter(onValidationCompleted, "onValidationCompleted");
        m175277L(hasFocus);
        if (!m175272G() || hasFocus) {
            m175278M(hasFocus);
            return;
        }
        m175279N();
        if (validate()) {
            onValidationCompleted.invoke();
        }
    }

    @Override // mu1.InterfaceC53210d
    /* renamed from: m, reason: from getter */
    public Icon getTrailingIcon() {
        return this.trailingIcon;
    }

    @Override // mu1.InterfaceC53210d
    @NotNull
    /* renamed from: o, reason: from getter */
    public InterfaceC60959b getConstraintHandler() {
        return this.constraintHandler;
    }

    @Override // mu1.InterfaceC53210d
    /* renamed from: p, reason: from getter */
    public Icon getLeadingIcon() {
        return this.leadingIcon;
    }

    @Override // ku1.InterfaceC42178b
    public void resetState() {
        m175278M(false);
        getErrorMessage().setValue(C45278k.m142997a(StringCompanionObject.f160334a));
        getResult().m91638a().setValue(getInitialValue());
    }

    @NotNull
    public String toString() {
        return "TextInputFieldState(id=" + this.id + ", initialValue=" + this.initialValue + ", label=" + this.label + ", placeholder=" + this.placeholder + ", required=" + this.required + ", readOnly=" + this.readOnly + ", errorMessage=" + this.errorMessage + ", enabled=" + this.enabled + ", inputType=" + this.inputType + ", instructions=" + this.instructions + ", mask=" + this.mask + ", constraintHandler=" + this.constraintHandler + ", fieldValidationHandler=" + this.fieldValidationHandler + ", remoteValidationType=" + this.remoteValidationType + ", trailingIcon=" + this.trailingIcon + ", leadingIcon=" + this.leadingIcon + ")";
    }

    @Override // mu1.AbstractC53213g
    /* renamed from: u */
    public String mo114300u() {
        return getFieldValidationHandler().mo190400f(getResult().m91638a().getValue());
    }

    @Override // mu1.AbstractC53213g
    /* renamed from: v */
    public boolean mo114285v() {
        return Intrinsics.m123810e(getResult().m91638a().getValue(), getInitialValue());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextInputFieldState(@NotNull String id4, @NotNull String initialValue, @NotNull String label, String str, boolean z14, boolean z15, @NotNull InterfaceC53449i1<String> errorMessage, boolean z16, @NotNull EnumC68191p inputType, String str2, String str3, @NotNull InterfaceC60959b constraintHandler, @NotNull InterfaceC60961d fieldValidationHandler, aa0 aa0Var, Icon icon, Icon icon2) {
        super(errorMessage);
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(initialValue, "initialValue");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(inputType, "inputType");
        Intrinsics.checkNotNullParameter(constraintHandler, "constraintHandler");
        Intrinsics.checkNotNullParameter(fieldValidationHandler, "fieldValidationHandler");
        this.id = id4;
        this.initialValue = initialValue;
        this.label = label;
        this.placeholder = str;
        this.required = z14;
        this.readOnly = z15;
        this.errorMessage = errorMessage;
        this.enabled = z16;
        this.inputType = inputType;
        this.instructions = str2;
        this.mask = str3;
        this.constraintHandler = constraintHandler;
        this.fieldValidationHandler = fieldValidationHandler;
        this.remoteValidationType = aa0Var;
        this.trailingIcon = icon;
        this.leadingIcon = icon2;
        this.result = new TextFieldResult(C53513x2.m167685f(getInitialValue(), null, 2, null));
        Boolean bool = Boolean.FALSE;
        this.focused = C53513x2.m167685f(bool, null, 2, null);
        this.focusedDirty = C53513x2.m167685f(bool, null, 2, null);
        this.visualTransformation = C53493s2.m167617d(new Function0() { // from class: nu1.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TextInputFieldState.m175267O(this.f222959d);
            }
        });
    }
}
