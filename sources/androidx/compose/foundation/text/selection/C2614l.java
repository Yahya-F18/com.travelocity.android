package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.selection.Selection;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p165d1.C21063i;
import p396l2.C42769r;
import p724x1.C81400d;
import p724x1.C81433t0;
import p724x1.C81435u0;
import p724x1.TextLayoutResult;

/* compiled from: MultiWidgetSelectionDelegate.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020#2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020#2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b&\u0010%J\u0017\u0010'\u001a\u00020#2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b'\u0010%J\u001d\u0010)\u001a\u00020(2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u001eH\u0016¢\u0006\u0004\b+\u0010,R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010-\u001a\u0004\b.\u0010/R\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u001c\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u00101R\u0018\u00104\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00106\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u00105R\u0018\u00108\u001a\u00020\u001e*\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u00107\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u00069"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/l;", "Landroidx/compose/foundation/text/selection/o;", "", "selectableId", "Lkotlin/Function0;", "Landroidx/compose/ui/layout/w;", "coordinatesCallback", "Lx1/o0;", "layoutResultCallback", "<init>", "(JLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/foundation/text/selection/e0;", "builder", "", "k", "(Landroidx/compose/foundation/text/selection/e0;)V", "Landroidx/compose/foundation/text/selection/q;", "j", "()Landroidx/compose/foundation/text/selection/q;", "selection", "", "isStartHandle", "Ld1/g;", PhoneLaunchActivity.TAG, "(Landroidx/compose/foundation/text/selection/q;Z)J", "r", "()Landroidx/compose/ui/layout/w;", "Lx1/d;", "getText", "()Lx1/d;", "", "offset", "Ld1/i;", "e", "(I)Ld1/i;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)F", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "Lx1/t0;", "l", "(I)J", "g", "()I", "J", "i", "()J", "b", "Lkotlin/jvm/functions/Function0;", "d", "Lx1/o0;", "_previousTextLayoutResult", "I", "_previousLastVisibleOffset", "(Lx1/o0;)I", "lastVisibleOffset", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.selection.l */
/* loaded from: classes.dex */
public final class C2614l implements InterfaceC2620o {

    /* renamed from: a, reason: from kotlin metadata */
    public final long selectableId;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function0<InterfaceC3348w> coordinatesCallback;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function0<TextLayoutResult> layoutResultCallback;

    /* renamed from: d, reason: from kotlin metadata */
    public TextLayoutResult _previousTextLayoutResult;

    /* renamed from: e, reason: from kotlin metadata */
    public int _previousLastVisibleOffset = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public C2614l(long j14, @NotNull Function0<? extends InterfaceC3348w> function0, @NotNull Function0<TextLayoutResult> function02) {
        this.selectableId = j14;
        this.coordinatesCallback = function0;
        this.layoutResultCallback = function02;
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC2620o
    /* renamed from: a */
    public float mo10166a(int offset) {
        int iM257705q;
        TextLayoutResult textLayoutResultInvoke = this.layoutResultCallback.invoke();
        if (textLayoutResultInvoke != null && (iM257705q = textLayoutResultInvoke.m257705q(offset)) < textLayoutResultInvoke.m257703n()) {
            return textLayoutResultInvoke.m257707s(iM257705q);
        }
        return -1.0f;
    }

    /* renamed from: b */
    public final synchronized int m10167b(TextLayoutResult textLayoutResult) {
        int iM257703n;
        try {
            if (this._previousTextLayoutResult != textLayoutResult) {
                if (!textLayoutResult.m257695f() || textLayoutResult.getMultiParagraph().getDidExceedMaxLines()) {
                    iM257703n = textLayoutResult.m257703n() - 1;
                } else {
                    int iM123974l = C41123b.m123974l(textLayoutResult.m257706r(C42769r.m134845f(textLayoutResult.getSize())), textLayoutResult.m257703n() - 1);
                    while (iM123974l >= 0 && textLayoutResult.m257710v(iM123974l) >= C42769r.m134845f(textLayoutResult.getSize())) {
                        iM123974l--;
                    }
                    iM257703n = C41123b.m123969g(iM123974l, 0);
                }
                this._previousLastVisibleOffset = textLayoutResult.m257704o(iM257703n, true);
                this._previousTextLayoutResult = textLayoutResult;
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return this._previousLastVisibleOffset;
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC2620o
    /* renamed from: c */
    public float mo10168c(int offset) {
        int iM257705q;
        TextLayoutResult textLayoutResultInvoke = this.layoutResultCallback.invoke();
        if (textLayoutResultInvoke != null && (iM257705q = textLayoutResultInvoke.m257705q(offset)) < textLayoutResultInvoke.m257703n()) {
            return textLayoutResultInvoke.m257708t(iM257705q);
        }
        return -1.0f;
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC2620o
    @NotNull
    /* renamed from: e */
    public C21063i mo10169e(int offset) {
        TextLayoutResult textLayoutResultInvoke = this.layoutResultCallback.invoke();
        if (textLayoutResultInvoke == null) {
            return C21063i.INSTANCE.m61942a();
        }
        int length = textLayoutResultInvoke.getLayoutInput().getText().length();
        return length < 1 ? C21063i.INSTANCE.m61942a() : textLayoutResultInvoke.m257693d(C41123b.m123979q(offset, 0, length - 1));
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC2620o
    /* renamed from: f */
    public long mo10170f(@NotNull Selection selection, boolean isStartHandle) {
        if ((isStartHandle && selection.getStart().getSelectableId() != getSelectableId()) || (!isStartHandle && selection.getEnd().getSelectableId() != getSelectableId())) {
            return C21061g.INSTANCE.m61907b();
        }
        if (mo10177r() == null) {
            return C21061g.INSTANCE.m61907b();
        }
        TextLayoutResult textLayoutResultInvoke = this.layoutResultCallback.invoke();
        if (textLayoutResultInvoke == null) {
            return C21061g.INSTANCE.m61907b();
        }
        return C2635v0.m10330b(textLayoutResultInvoke, C41123b.m123979q((isStartHandle ? selection.getStart() : selection.getEnd()).getOffset(), 0, m10167b(textLayoutResultInvoke)), isStartHandle, selection.getHandlesCrossed());
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC2620o
    /* renamed from: g */
    public int mo10171g() {
        TextLayoutResult textLayoutResultInvoke = this.layoutResultCallback.invoke();
        if (textLayoutResultInvoke == null) {
            return 0;
        }
        return m10167b(textLayoutResultInvoke);
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC2620o
    @NotNull
    public C81400d getText() {
        TextLayoutResult textLayoutResultInvoke = this.layoutResultCallback.invoke();
        return textLayoutResultInvoke == null ? new C81400d("", null, null, 6, null) : textLayoutResultInvoke.getLayoutInput().getText();
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC2620o
    /* renamed from: h */
    public float mo10172h(int offset) {
        int iM257705q;
        TextLayoutResult textLayoutResultInvoke = this.layoutResultCallback.invoke();
        if (textLayoutResultInvoke == null || (iM257705q = textLayoutResultInvoke.m257705q(offset)) >= textLayoutResultInvoke.m257703n()) {
            return -1.0f;
        }
        float fM257710v = textLayoutResultInvoke.m257710v(iM257705q);
        return ((textLayoutResultInvoke.m257702m(iM257705q) - fM257710v) / 2) + fM257710v;
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC2620o
    /* renamed from: i, reason: from getter */
    public long getSelectableId() {
        return this.selectableId;
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC2620o
    /* renamed from: j */
    public Selection mo10174j() {
        TextLayoutResult textLayoutResultInvoke = this.layoutResultCallback.invoke();
        if (textLayoutResultInvoke == null) {
            return null;
        }
        int length = textLayoutResultInvoke.getLayoutInput().getText().length();
        return new Selection(new Selection.AnchorInfo(textLayoutResultInvoke.m257692c(0), 0, getSelectableId()), new Selection.AnchorInfo(textLayoutResultInvoke.m257692c(Math.max(length - 1, 0)), length, getSelectableId()), false);
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC2620o
    /* renamed from: k */
    public void mo10175k(@NotNull C2601e0 builder) {
        TextLayoutResult textLayoutResultInvoke;
        InterfaceC3348w interfaceC3348wMo10177r = mo10177r();
        if (interfaceC3348wMo10177r == null || (textLayoutResultInvoke = this.layoutResultCallback.invoke()) == null) {
            return;
        }
        InterfaceC3348w containerCoordinates = builder.getContainerCoordinates();
        C21061g.Companion companion = C21061g.INSTANCE;
        long jMo14058s0 = containerCoordinates.mo14058s0(interfaceC3348wMo10177r, companion.m61908c());
        C2616m.m10178a(builder, textLayoutResultInvoke, C21061g.m61900q(builder.getCurrentPosition(), jMo14058s0), C21062h.m61912d(builder.getPreviousHandlePosition()) ? companion.m61907b() : C21061g.m61900q(builder.getPreviousHandlePosition(), jMo14058s0), getSelectableId());
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC2620o
    /* renamed from: l */
    public long mo10176l(int offset) {
        TextLayoutResult textLayoutResultInvoke = this.layoutResultCallback.invoke();
        if (textLayoutResultInvoke == null) {
            return C81433t0.INSTANCE.m257772a();
        }
        int iM10167b = m10167b(textLayoutResultInvoke);
        if (iM10167b < 1) {
            return C81433t0.INSTANCE.m257772a();
        }
        int iM257705q = textLayoutResultInvoke.m257705q(C41123b.m123979q(offset, 0, iM10167b - 1));
        return C81435u0.m257778b(textLayoutResultInvoke.m257709u(iM257705q), textLayoutResultInvoke.m257704o(iM257705q, true));
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC2620o
    /* renamed from: r */
    public InterfaceC3348w mo10177r() {
        InterfaceC3348w interfaceC3348wInvoke = this.coordinatesCallback.invoke();
        if (interfaceC3348wInvoke == null || !interfaceC3348wInvoke.isAttached()) {
            return null;
        }
        return interfaceC3348wInvoke;
    }
}
