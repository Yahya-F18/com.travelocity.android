package ju1;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import gu1.TextFieldResult;
import io.ably.lib.transport.Defaults;
import ju1.InterfaceC38148e;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import lt1.C45278k;
import mu1.AbstractC53213g;
import org.jetbrains.annotations.NotNull;
import pt1.InterfaceC60959b;
import pt1.InterfaceC60961d;
import sb3.EnumC68191p;
import zt1.AbstractC88545a;

/* compiled from: DateInputFieldState.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0081\b\u0018\u00002\u00020\u00012\u00020\u0002B\u009b\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u001bH\u0016¢\u0006\u0004\b!\u0010\u001dJ\u000f\u0010\"\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\"\u0010#J%\u0010'\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020\f2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001b0%H\u0016¢\u0006\u0004\b'\u0010(J\u0011\u0010)\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b)\u0010#J\u000f\u0010*\u001a\u00020\fH\u0016¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b,\u0010#J\u0010\u0010.\u001a\u00020-HÖ\u0001¢\u0006\u0004\b.\u0010/J\u001a\u00102\u001a\u00020\f2\b\u00101\u001a\u0004\u0018\u000100HÖ\u0003¢\u0006\u0004\b2\u00103R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u0010#R\u001a\u0010\u0005\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b7\u00105\u001a\u0004\b8\u0010#R\u001a\u0010\u0006\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b9\u00105\u001a\u0004\b:\u0010#R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b?\u00105\u001a\u0004\b@\u0010#R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u001a\u0010\r\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010+R\u001a\u0010\u000e\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bH\u0010F\u001a\u0004\bI\u0010+R\u001a\u0010\u000f\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010F\u001a\u0004\b?\u0010+R\u001a\u0010\u0011\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\u001a\u0010\u0013\u001a\u00020\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u001a\u0010\u0015\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\bT\u0010V\u001a\u0004\bW\u0010XR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\bY\u0010V\u001a\u0004\bZ\u0010XR\u001c\u0010_\u001a\u0004\u0018\u00010[8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b9\u0010^R+\u0010e\u001a\u00020\f2\u0006\u0010`\u001a\u00020\f8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\ba\u0010B\u001a\u0004\bb\u0010+\"\u0004\bc\u0010dR+\u0010i\u001a\u00020\f2\u0006\u0010`\u001a\u00020\f8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bf\u0010B\u001a\u0004\bg\u0010+\"\u0004\bh\u0010d¨\u0006j"}, m122960d2 = {"Lju1/d;", "Lju1/e;", "Lmu1/g;", "", "id", "initialValue", PillElement.JSON_PROPERTY_LABEL, "Lgu1/d;", "result", "placeholder", "Ln0/i1;", "errorMessage", "", "enabled", "readOnly", "required", "Lsb3/p;", "inputType", "Lpt1/d;", "fieldValidationHandler", "Lpt1/b;", "constraintHandler", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "trailingIcon", "leadingIcon", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgu1/d;Ljava/lang/String;Ln0/i1;ZZZLsb3/p;Lpt1/d;Lpt1/b;Lcom/bex/graphqlmodels/egds/fragment/Icon;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "", "I", "()V", "newValue", "F", "(Ljava/lang/String;)V", "resetState", "getValue", "()Ljava/lang/String;", "hasFocus", "Lkotlin/Function0;", "onValidationCompleted", "k", "(ZLkotlin/jvm/functions/Function0;)V", "u", Defaults.ABLY_VERSION_PARAM, "()Z", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "getId", "d", "D", "e", "getLabel", PhoneLaunchActivity.TAG, "Lgu1/d;", "E", "()Lgu1/d;", "g", "getPlaceholder", "h", "Ln0/i1;", "getErrorMessage", "()Ln0/i1;", "i", "Z", "getEnabled", "j", "getReadOnly", "l", "Lsb3/p;", "getInputType", "()Lsb3/p;", "m", "Lpt1/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lpt1/d;", "n", "Lpt1/b;", "o", "()Lpt1/b;", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "getTrailingIcon", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "p", "getLeadingIcon", "Lzt1/a;", "q", "Lzt1/a;", "()Lzt1/a;", "visualTransformation", "<set-?>", "r", "getFocused", "G", "(Z)V", "focused", "s", "C", "H", "focusedDirty", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ju1.d, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class DateInputFieldState extends AbstractC53213g implements InterfaceC38148e {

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
    @NotNull
    public final TextFieldResult result;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String placeholder;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC53449i1<String> errorMessage;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final boolean enabled;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final boolean readOnly;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final boolean required;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC68191p inputType;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC60961d fieldValidationHandler;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC60959b constraintHandler;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final Icon trailingIcon;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final Icon leadingIcon;

    /* renamed from: q, reason: from kotlin metadata */
    public final AbstractC88545a visualTransformation;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 focused;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 focusedDirty;

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ DateInputFieldState(java.lang.String r18, java.lang.String r19, java.lang.String r20, gu1.TextFieldResult r21, java.lang.String r22, kotlin.InterfaceC53449i1 r23, boolean r24, boolean r25, boolean r26, sb3.EnumC68191p r27, pt1.InterfaceC60961d r28, pt1.InterfaceC60959b r29, com.bex.graphqlmodels.egds.fragment.Icon r30, com.bex.graphqlmodels.egds.fragment.Icon r31, int r32, kotlin.jvm.internal.DefaultConstructorMarker r33) {
        /*
            r17 = this;
            r0 = r32
            r1 = r0 & 2
            if (r1 == 0) goto Le
            kotlin.jvm.internal.StringCompanionObject r1 = kotlin.jvm.internal.StringCompanionObject.f160334a
            java.lang.String r1 = lt1.C45278k.m142997a(r1)
            r4 = r1
            goto L10
        Le:
            r4 = r19
        L10:
            r1 = r0 & 4
            if (r1 == 0) goto L1c
            kotlin.jvm.internal.StringCompanionObject r1 = kotlin.jvm.internal.StringCompanionObject.f160334a
            java.lang.String r1 = lt1.C45278k.m142997a(r1)
            r5 = r1
            goto L1e
        L1c:
            r5 = r20
        L1e:
            r1 = r0 & 8
            r2 = 0
            r3 = 2
            if (r1 == 0) goto L2f
            gu1.d r1 = new gu1.d
            n0.i1 r6 = kotlin.C53493s2.m167624k(r4, r2, r3, r2)
            r1.<init>(r6)
            r6 = r1
            goto L31
        L2f:
            r6 = r21
        L31:
            r1 = r0 & 16
            if (r1 == 0) goto L37
            r7 = r2
            goto L39
        L37:
            r7 = r22
        L39:
            r1 = r0 & 32
            if (r1 == 0) goto L49
            kotlin.jvm.internal.StringCompanionObject r1 = kotlin.jvm.internal.StringCompanionObject.f160334a
            java.lang.String r1 = lt1.C45278k.m142997a(r1)
            n0.i1 r1 = kotlin.C53493s2.m167624k(r1, r2, r3, r2)
            r8 = r1
            goto L4b
        L49:
            r8 = r23
        L4b:
            r1 = r0 & 64
            if (r1 == 0) goto L52
            r1 = 1
            r9 = r1
            goto L54
        L52:
            r9 = r24
        L54:
            r1 = r0 & 128(0x80, float:1.794E-43)
            r3 = 0
            if (r1 == 0) goto L5b
            r10 = r3
            goto L5d
        L5b:
            r10 = r25
        L5d:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L63
            r11 = r3
            goto L65
        L63:
            r11 = r26
        L65:
            r1 = r0 & 512(0x200, float:7.175E-43)
            if (r1 == 0) goto L6d
            sb3.p r1 = sb3.EnumC68191p.f272823k
            r12 = r1
            goto L6f
        L6d:
            r12 = r27
        L6f:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L7a
            pt1.j r1 = new pt1.j
            r1.<init>()
            r14 = r1
            goto L7c
        L7a:
            r14 = r29
        L7c:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L82
            r15 = r2
            goto L84
        L82:
            r15 = r30
        L84:
            r0 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r0 == 0) goto L91
            r16 = r2
            r3 = r18
            r13 = r28
            r2 = r17
            goto L99
        L91:
            r16 = r31
            r2 = r17
            r3 = r18
            r13 = r28
        L99:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ju1.DateInputFieldState.<init>(java.lang.String, java.lang.String, java.lang.String, gu1.d, java.lang.String, n0.i1, boolean, boolean, boolean, sb3.p, pt1.d, pt1.b, com.bex.graphqlmodels.egds.fragment.Icon, com.bex.graphqlmodels.egds.fragment.Icon, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    /* renamed from: I */
    private final void m114287I() {
        InterfaceC53449i1<String> interfaceC53449i1M91638a = getResult().m91638a();
        interfaceC53449i1M91638a.setValue(StringsKt.m130352t1(interfaceC53449i1M91638a.getValue()).toString());
    }

    @NotNull
    /* renamed from: A */
    public String m114288A(@NotNull String str) {
        return InterfaceC38148e.a.m114301a(this, str);
    }

    @NotNull
    /* renamed from: B */
    public String m114289B(@NotNull String str) {
        return InterfaceC38148e.a.m114302b(this, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: C */
    public boolean m114290C() {
        return ((Boolean) this.focusedDirty.getValue()).booleanValue();
    }

    @NotNull
    /* renamed from: D, reason: from getter */
    public String getInitialValue() {
        return this.initialValue;
    }

    @Override // ku1.InterfaceC42179c
    @NotNull
    /* renamed from: E, reason: from getter */
    public TextFieldResult getResult() {
        return this.result;
    }

    @Override // ku1.InterfaceC42179c
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public void mo114284f(@NotNull String newValue) {
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        if (Intrinsics.m123810e(newValue, getResult().m91638a().getValue())) {
            return;
        }
        getResult().m91638a().setValue(m114289B(m114288A(newValue)));
    }

    /* renamed from: G */
    public void m114294G(boolean z14) {
        this.focused.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: H */
    public void m114295H(boolean z14) {
        this.focusedDirty.setValue(Boolean.valueOf(z14));
    }

    @Override // mu1.InterfaceC53211e
    @NotNull
    /* renamed from: a, reason: from getter */
    public InterfaceC60961d getFieldValidationHandler() {
        return this.fieldValidationHandler;
    }

    @Override // mu1.InterfaceC53210d
    /* renamed from: e, reason: from getter */
    public AbstractC88545a getVisualTransformation() {
        return this.visualTransformation;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DateInputFieldState)) {
            return false;
        }
        DateInputFieldState dateInputFieldState = (DateInputFieldState) other;
        return Intrinsics.m123810e(this.id, dateInputFieldState.id) && Intrinsics.m123810e(this.initialValue, dateInputFieldState.initialValue) && Intrinsics.m123810e(this.label, dateInputFieldState.label) && Intrinsics.m123810e(this.result, dateInputFieldState.result) && Intrinsics.m123810e(this.placeholder, dateInputFieldState.placeholder) && Intrinsics.m123810e(this.errorMessage, dateInputFieldState.errorMessage) && this.enabled == dateInputFieldState.enabled && this.readOnly == dateInputFieldState.readOnly && this.required == dateInputFieldState.required && this.inputType == dateInputFieldState.inputType && Intrinsics.m123810e(this.fieldValidationHandler, dateInputFieldState.fieldValidationHandler) && Intrinsics.m123810e(this.constraintHandler, dateInputFieldState.constraintHandler) && Intrinsics.m123810e(this.trailingIcon, dateInputFieldState.trailingIcon) && Intrinsics.m123810e(this.leadingIcon, dateInputFieldState.leadingIcon);
    }

    @Override // ku1.InterfaceC42179c
    /* renamed from: g, reason: from getter */
    public boolean getRequired() {
        return this.required;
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
        int iHashCode = ((((((this.id.hashCode() * 31) + this.initialValue.hashCode()) * 31) + this.label.hashCode()) * 31) + this.result.hashCode()) * 31;
        String str = this.placeholder;
        int iHashCode2 = (((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.errorMessage.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31) + Boolean.hashCode(this.readOnly)) * 31) + Boolean.hashCode(this.required)) * 31) + this.inputType.hashCode()) * 31) + this.fieldValidationHandler.hashCode()) * 31) + this.constraintHandler.hashCode()) * 31;
        Icon icon = this.trailingIcon;
        int iHashCode3 = (iHashCode2 + (icon == null ? 0 : icon.hashCode())) * 31;
        Icon icon2 = this.leadingIcon;
        return iHashCode3 + (icon2 != null ? icon2.hashCode() : 0);
    }

    @Override // mu1.InterfaceC53208b
    /* renamed from: k */
    public void mo114298k(boolean hasFocus, @NotNull Function0<Unit> onValidationCompleted) {
        Intrinsics.checkNotNullParameter(onValidationCompleted, "onValidationCompleted");
        m114294G(hasFocus);
        if (!m114290C() || hasFocus) {
            m114295H(hasFocus);
        } else {
            m114287I();
        }
    }

    @Override // mu1.InterfaceC53210d
    @NotNull
    /* renamed from: o, reason: from getter */
    public InterfaceC60959b getConstraintHandler() {
        return this.constraintHandler;
    }

    @Override // ku1.InterfaceC42178b
    public void resetState() {
        getErrorMessage().setValue(C45278k.m142997a(StringCompanionObject.f160334a));
        getResult().m91638a().setValue(getInitialValue());
    }

    @NotNull
    public String toString() {
        return "DateInputFieldState(id=" + this.id + ", initialValue=" + this.initialValue + ", label=" + this.label + ", result=" + this.result + ", placeholder=" + this.placeholder + ", errorMessage=" + this.errorMessage + ", enabled=" + this.enabled + ", readOnly=" + this.readOnly + ", required=" + this.required + ", inputType=" + this.inputType + ", fieldValidationHandler=" + this.fieldValidationHandler + ", constraintHandler=" + this.constraintHandler + ", trailingIcon=" + this.trailingIcon + ", leadingIcon=" + this.leadingIcon + ")";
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
    public DateInputFieldState(@NotNull String id4, @NotNull String initialValue, @NotNull String label, @NotNull TextFieldResult result, String str, @NotNull InterfaceC53449i1<String> errorMessage, boolean z14, boolean z15, boolean z16, @NotNull EnumC68191p inputType, @NotNull InterfaceC60961d fieldValidationHandler, @NotNull InterfaceC60959b constraintHandler, Icon icon, Icon icon2) {
        super(errorMessage);
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(initialValue, "initialValue");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(inputType, "inputType");
        Intrinsics.checkNotNullParameter(fieldValidationHandler, "fieldValidationHandler");
        Intrinsics.checkNotNullParameter(constraintHandler, "constraintHandler");
        this.id = id4;
        this.initialValue = initialValue;
        this.label = label;
        this.result = result;
        this.placeholder = str;
        this.errorMessage = errorMessage;
        this.enabled = z14;
        this.readOnly = z15;
        this.required = z16;
        this.inputType = inputType;
        this.fieldValidationHandler = fieldValidationHandler;
        this.constraintHandler = constraintHandler;
        this.trailingIcon = icon;
        this.leadingIcon = icon2;
        Boolean bool = Boolean.FALSE;
        this.focused = C53513x2.m167685f(bool, null, 2, null);
        this.focusedDirty = C53513x2.m167685f(bool, null, 2, null);
    }
}
