package jr2;

import ar2.InterfaceC5119b;
import ar2.OptionSelection;
import ar2.RangeSelection;
import ar2.RangeTextSelection;
import ar2.StepInputSelection;
import ar2.TextInputSelection;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ie.RangeValue;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kr2.BasicFilterPayload;
import kr2.C41583c;
import kr2.InterfaceC41584d;
import md0.vk3;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p689w1.EnumC78664a;
import p813zj.ShoppingRangeFilterOption;
import p813zj.ShoppingRangeTextFilterOption;
import p813zj.ShoppingSelectableFilterOption;
import p813zj.ShoppingStepInputField;
import p813zj.ShoppingTextInputField;
import vj0.InterfaceC77835d;
import xv3.InterfaceC84103o0;

/* compiled from: SortAndFilterSignalSubscribeExtensions.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u001a/\u0010\u0007\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a/\u0010\r\u001a\u00020\u0005*\u00020\t2\u0006\u0010\n\u001a\u00020\u00042\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00050\u0003H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a/\u0010\u0010\u001a\u00020\u0005*\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00042\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00050\u0003H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001aa\u0010\u001b\u001a\u00020\u0005*\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00042!\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00050\u00032!\u0010\u001a\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00050\u0003H\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a/\u0010\u001f\u001a\u00020\u0005*\u00020\u001d2\u0006\u0010\n\u001a\u00020\u00042\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00050\u0003H\u0000¢\u0006\u0004\b\u001f\u0010 \u001a/\u0010#\u001a\u00020\u0005*\u00020!2\u0006\u0010\n\u001a\u00020\u00042\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00050\u0003H\u0000¢\u0006\u0004\b#\u0010$\u001a\u0013\u0010%\u001a\u00020\u000b*\u00020\tH\u0002¢\u0006\u0004\b%\u0010&\u001a\u0013\u0010'\u001a\u00020\u000b*\u00020\u000fH\u0002¢\u0006\u0004\b'\u0010(\u001a\u0013\u0010)\u001a\u00020\u000b*\u00020\u001dH\u0002¢\u0006\u0004\b)\u0010*\u001a\u0013\u0010+\u001a\u00020\u000b*\u00020!H\u0002¢\u0006\u0004\b+\u0010,¨\u0006-"}, m122960d2 = {"Lvj0/d;", "Lxv3/o0;", "scope", "Lkotlin/Function1;", "Lkr2/c;", "", "onSignal", PhoneLaunchActivity.TAG, "(Lvj0/d;Lxv3/o0;Lkotlin/jvm/functions/Function1;)V", "Lzj/e6;", "signal", "Lar2/b;", "onValueChanged", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lzj/e6;Lkr2/c;Lkotlin/jvm/functions/Function1;)V", "Lzj/o6;", "b", "(Lzj/o6;Lkr2/c;Lkotlin/jvm/functions/Function1;)V", "Lzj/g7;", "data", "Lw1/a;", "Lkotlin/ParameterName;", "name", "checked", "checkboxState", "action", "onCheckboxChanged", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lzj/g7;Lkr2/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lzj/pb;", "onStepInputChanged", "d", "(Lzj/pb;Lkr2/c;Lkotlin/jvm/functions/Function1;)V", "Lzj/wb;", "onTextInputChanged", "e", "(Lzj/wb;Lkr2/c;Lkotlin/jvm/functions/Function1;)V", "g", "(Lzj/e6;)Lar2/b;", "h", "(Lzj/o6;)Lar2/b;", "i", "(Lzj/pb;)Lar2/b;", "j", "(Lzj/wb;)Lar2/b;", "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jr2.b */
/* loaded from: classes2.dex */
public final class C37920b {

    /* compiled from: SortAndFilterSignalSubscribeExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jr2.b$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f145767a;

        static {
            int[] iArr = new int[vk3.values().length];
            try {
                iArr[vk3.f204794g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[vk3.f204795h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f145767a = iArr;
        }
    }

    /* renamed from: a */
    public static final void m113641a(@NotNull ShoppingRangeFilterOption shoppingRangeFilterOption, @NotNull C41583c signal, @NotNull Function1<? super InterfaceC5119b, Unit> onValueChanged) {
        Intrinsics.checkNotNullParameter(shoppingRangeFilterOption, "<this>");
        Intrinsics.checkNotNullParameter(signal, "signal");
        Intrinsics.checkNotNullParameter(onValueChanged, "onValueChanged");
        InterfaceC41584d payload = signal.getPayload();
        BasicFilterPayload basicFilterPayload = payload instanceof BasicFilterPayload ? (BasicFilterPayload) payload : null;
        if (basicFilterPayload != null && basicFilterPayload.getType() == vk3.f204795h) {
            onValueChanged.invoke(m113647g(shoppingRangeFilterOption));
        }
    }

    /* renamed from: b */
    public static final void m113642b(@NotNull ShoppingRangeTextFilterOption shoppingRangeTextFilterOption, @NotNull C41583c signal, @NotNull Function1<? super InterfaceC5119b, Unit> onValueChanged) {
        Intrinsics.checkNotNullParameter(shoppingRangeTextFilterOption, "<this>");
        Intrinsics.checkNotNullParameter(signal, "signal");
        Intrinsics.checkNotNullParameter(onValueChanged, "onValueChanged");
        InterfaceC41584d payload = signal.getPayload();
        BasicFilterPayload basicFilterPayload = payload instanceof BasicFilterPayload ? (BasicFilterPayload) payload : null;
        if (basicFilterPayload != null && basicFilterPayload.getType() == vk3.f204795h) {
            onValueChanged.invoke(m113648h(shoppingRangeTextFilterOption));
        }
    }

    /* renamed from: c */
    public static final void m113643c(@NotNull ShoppingSelectableFilterOption shoppingSelectableFilterOption, @NotNull C41583c data, @NotNull Function1<? super EnumC78664a, Unit> checkboxState, @NotNull Function1<? super InterfaceC5119b, Unit> onCheckboxChanged) {
        Intrinsics.checkNotNullParameter(shoppingSelectableFilterOption, "<this>");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(checkboxState, "checkboxState");
        Intrinsics.checkNotNullParameter(onCheckboxChanged, "onCheckboxChanged");
        InterfaceC41584d payload = data.getPayload();
        BasicFilterPayload basicFilterPayload = payload instanceof BasicFilterPayload ? (BasicFilterPayload) payload : null;
        if (basicFilterPayload == null) {
            return;
        }
        basicFilterPayload.getFilterId();
        int i14 = a.f145767a[basicFilterPayload.getType().ordinal()];
        Pair pairM122991a = i14 != 1 ? i14 != 2 ? TuplesKt.m122991a(null, null) : TuplesKt.m122991a(EnumC78664a.Off, Boolean.FALSE) : TuplesKt.m122991a(EnumC78664a.On, Boolean.TRUE);
        EnumC78664a enumC78664a = (EnumC78664a) pairM122991a.m122967a();
        Boolean bool = (Boolean) pairM122991a.m122968b();
        if (enumC78664a != null) {
            checkboxState.invoke(enumC78664a);
        }
        if (bool != null) {
            onCheckboxChanged.invoke(InterfaceC5119b.INSTANCE.m24122a(new OptionSelection(ShoppingSelectableFilterOption.m275361b(shoppingSelectableFilterOption, null, null, null, null, bool.booleanValue(), false, false, null, null, null, null, null, 4079, null))));
        }
    }

    /* renamed from: d */
    public static final void m113644d(@NotNull ShoppingStepInputField shoppingStepInputField, @NotNull C41583c signal, @NotNull Function1<? super InterfaceC5119b, Unit> onStepInputChanged) {
        Intrinsics.checkNotNullParameter(shoppingStepInputField, "<this>");
        Intrinsics.checkNotNullParameter(signal, "signal");
        Intrinsics.checkNotNullParameter(onStepInputChanged, "onStepInputChanged");
        InterfaceC41584d payload = signal.getPayload();
        BasicFilterPayload basicFilterPayload = payload instanceof BasicFilterPayload ? (BasicFilterPayload) payload : null;
        if (basicFilterPayload != null && basicFilterPayload.getType() == vk3.f204795h) {
            onStepInputChanged.invoke(m113649i(shoppingStepInputField));
        }
    }

    /* renamed from: e */
    public static final void m113645e(@NotNull ShoppingTextInputField shoppingTextInputField, @NotNull C41583c signal, @NotNull Function1<? super InterfaceC5119b, Unit> onTextInputChanged) {
        Intrinsics.checkNotNullParameter(shoppingTextInputField, "<this>");
        Intrinsics.checkNotNullParameter(signal, "signal");
        Intrinsics.checkNotNullParameter(onTextInputChanged, "onTextInputChanged");
        InterfaceC41584d payload = signal.getPayload();
        BasicFilterPayload basicFilterPayload = payload instanceof BasicFilterPayload ? (BasicFilterPayload) payload : null;
        if (basicFilterPayload != null && basicFilterPayload.getType() == vk3.f204795h) {
            onTextInputChanged.invoke(m113650j(shoppingTextInputField));
        }
    }

    /* renamed from: f */
    public static final void m113646f(@NotNull InterfaceC77835d interfaceC77835d, @NotNull InterfaceC84103o0 scope, @NotNull Function1<? super C41583c, Unit> onSignal) {
        Intrinsics.checkNotNullParameter(interfaceC77835d, "<this>");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(onSignal, "onSignal");
        InterfaceC77835d.a.m244739a(interfaceC77835d, Reflection.m123839c(C41583c.class), scope, null, null, onSignal, 12, null);
    }

    /* renamed from: g */
    public static final InterfaceC5119b m113647g(ShoppingRangeFilterOption shoppingRangeFilterOption) {
        return InterfaceC5119b.INSTANCE.m24122a(new RangeSelection(ShoppingRangeFilterOption.m275173b(shoppingRangeFilterOption, null, null, new ShoppingRangeFilterOption.Selected("", new RangeValue(shoppingRangeFilterOption.getSelected().getRangeValue().getId(), shoppingRangeFilterOption.getCharacteristics().getShoppingRangeCharacteristics().m276383e(), shoppingRangeFilterOption.getCharacteristics().getShoppingRangeCharacteristics().m276382d())), null, null, null, null, null, null, null, 1019, null)));
    }

    /* renamed from: h */
    public static final InterfaceC5119b m113648h(ShoppingRangeTextFilterOption shoppingRangeTextFilterOption) {
        return InterfaceC5119b.INSTANCE.m24122a(new RangeTextSelection(ShoppingRangeTextFilterOption.m275808b(shoppingRangeTextFilterOption, null, null, new ShoppingRangeTextFilterOption.Selected("", new RangeValue(shoppingRangeTextFilterOption.getSelected().getRangeValue().getId(), shoppingRangeTextFilterOption.getCharacteristics().getShoppingRangeTextCharacteristics().getMin(), shoppingRangeTextFilterOption.getCharacteristics().getShoppingRangeTextCharacteristics().getMax())), null, null, null, null, null, 251, null)));
    }

    /* renamed from: i */
    public static final InterfaceC5119b m113649i(ShoppingStepInputField shoppingStepInputField) {
        InterfaceC5119b.Companion companion = InterfaceC5119b.INSTANCE;
        ShoppingStepInputField.StepInput stepInput = shoppingStepInputField.getStepInput();
        Integer min = shoppingStepInputField.getStepInput().getMin();
        return companion.m24122a(new StepInputSelection(ShoppingStepInputField.m275890b(shoppingStepInputField, null, null, null, ShoppingStepInputField.StepInput.m275907b(stepInput, null, null, null, null, null, null, null, null, min != null ? min.intValue() : 0, SuggestionResultType.REGION, null), null, null, null, 119, null)));
    }

    /* renamed from: j */
    public static final InterfaceC5119b m113650j(ShoppingTextInputField shoppingTextInputField) {
        return InterfaceC5119b.INSTANCE.m24122a(new TextInputSelection(shoppingTextInputField.m276277a((65407 & 1) != 0 ? shoppingTextInputField.__typename : null, (65407 & 2) != 0 ? shoppingTextInputField.action : null, (65407 & 4) != 0 ? shoppingTextInputField.id : null, (65407 & 8) != 0 ? shoppingTextInputField.label : null, (65407 & 16) != 0 ? shoppingTextInputField.placeholder : null, (65407 & 32) != 0 ? shoppingTextInputField.primary : null, (65407 & 64) != 0 ? shoppingTextInputField.secondary : null, (65407 & 128) != 0 ? shoppingTextInputField.selected : "", (65407 & 256) != 0 ? shoppingTextInputField.typeaheadInfo : null, (65407 & 512) != 0 ? shoppingTextInputField.icon : null, (65407 & 1024) != 0 ? shoppingTextInputField.analytics : null, (65407 & 2048) != 0 ? shoppingTextInputField.multiSelections : null, (65407 & 4096) != 0 ? shoppingTextInputField.autoSuggest : null, (65407 & Segment.SIZE) != 0 ? shoppingTextInputField.textInputReceivers : null, (65407 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? shoppingTextInputField.textInputEmitters : null, (65407 & 32768) != 0 ? shoppingTextInputField.shoppingSortAndFilterCommonFields : null), null, 2, null));
    }
}
