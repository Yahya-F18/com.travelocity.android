package p395l1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: InputModeManager.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR1\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00028V@VX\u0096\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\t\u0010\u000e\"\u0004\b\f\u0010\u000f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0011"}, m122960d2 = {"Ll1/c;", "Ll1/b;", "Ll1/a;", "initialInputMode", "Lkotlin/Function1;", "", "onRequestInputModeChange", "<init>", "(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function1;", "<set-?>", "b", "Ln0/i1;", "()I", "(I)V", "inputMode", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l1.c */
/* loaded from: classes.dex */
public final class C42630c implements InterfaceC42629b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function1<C42628a, Boolean> onRequestInputModeChange;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 inputMode;

    public /* synthetic */ C42630c(int i14, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p395l1.InterfaceC42629b
    /* renamed from: a */
    public int mo134314a() {
        return ((C42628a) this.inputMode.getValue()).getValue();
    }

    /* renamed from: b */
    public void m134315b(int i14) {
        this.inputMode.setValue(C42628a.m134305c(i14));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C42630c(int i14, Function1<? super C42628a, Boolean> function1) {
        this.onRequestInputModeChange = function1;
        this.inputMode = C53513x2.m167685f(C42628a.m134305c(i14), null, 2, null);
    }
}
