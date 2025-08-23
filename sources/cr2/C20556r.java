package cr2;

import ar2.AbstractC5120c;
import ar2.C5118a;
import ar2.InterfaceC5119b;
import ar2.ResetFilterByIdSelection;
import ar2.StepInputSelection;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingStepInputField;

/* compiled from: ShoppingStepInputFieldExtension.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aA\u0010\u0007\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0006*\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\u000e\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a+\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lzj/pb;", "Lar2/b;", "action", "", "Lar2/c;", "prevSelections", "Lkotlin/Pair;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lzj/pb;Lar2/b;Ljava/util/List;)Lkotlin/Pair;", "option", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lzj/pb;)Lzj/pb;", "Lar2/j;", "selection", "d", "(Lzj/pb;Lar2/j;)Lzj/pb;", "newSelection", "b", "(Ljava/util/List;Lar2/j;)Ljava/util/List;", "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cr2.r */
/* loaded from: classes2.dex */
public final class C20556r {
    /* renamed from: a */
    public static final ShoppingStepInputField m60033a(ShoppingStepInputField shoppingStepInputField) {
        ShoppingStepInputField.StepInput stepInput = shoppingStepInputField.getStepInput();
        Integer min = shoppingStepInputField.getStepInput().getMin();
        return ShoppingStepInputField.m275890b(shoppingStepInputField, null, null, null, ShoppingStepInputField.StepInput.m275907b(stepInput, null, null, null, null, null, null, null, null, min != null ? min.intValue() : 0, SuggestionResultType.REGION, null), null, null, null, 119, null);
    }

    /* renamed from: b */
    public static final List<AbstractC5120c> m60034b(List<? extends AbstractC5120c> list, StepInputSelection stepInputSelection) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            AbstractC5120c abstractC5120c = (AbstractC5120c) obj;
            if (!(abstractC5120c instanceof StepInputSelection) || !Intrinsics.m123810e(((StepInputSelection) abstractC5120c).getField().getStepInputId(), stepInputSelection.getField().getStepInputId())) {
                arrayList.add(obj);
            }
        }
        List<AbstractC5120c> listT1 = CollectionsKt.m123358t1(arrayList);
        listT1.add(stepInputSelection);
        return listT1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [T, java.util.ArrayList, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r6v5, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v6, types: [T, java.util.List] */
    @NotNull
    /* renamed from: c */
    public static final Pair<ShoppingStepInputField, List<AbstractC5120c>> m60035c(ShoppingStepInputField shoppingStepInputField, @NotNull InterfaceC5119b action, @NotNull List<? extends AbstractC5120c> prevSelections) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(prevSelections, "prevSelections");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f160328d = prevSelections;
        if (shoppingStepInputField != null) {
            AbstractC5120c selection = action.getSelection();
            if (selection instanceof C5118a) {
                shoppingStepInputField = m60033a(shoppingStepInputField);
                objectRef.f160328d = C41063f.m123527n();
            } else if (selection instanceof StepInputSelection) {
                StepInputSelection stepInputSelection = (StepInputSelection) selection;
                shoppingStepInputField = m60036d(shoppingStepInputField, stepInputSelection);
                objectRef.f160328d = m60034b(prevSelections, stepInputSelection);
            } else if (selection instanceof ResetFilterByIdSelection) {
                ResetFilterByIdSelection resetFilterByIdSelection = (ResetFilterByIdSelection) selection;
                if (Intrinsics.m123810e(shoppingStepInputField.getStepInputId(), resetFilterByIdSelection.getId())) {
                    shoppingStepInputField = m60033a(shoppingStepInputField);
                }
                ?? arrayList = new ArrayList();
                for (Object obj : prevSelections) {
                    AbstractC5120c abstractC5120c = (AbstractC5120c) obj;
                    if (!(abstractC5120c instanceof StepInputSelection) || !Intrinsics.m123810e(((StepInputSelection) abstractC5120c).getField().getStepInputId(), resetFilterByIdSelection.getId())) {
                        arrayList.add(obj);
                    }
                }
                objectRef.f160328d = arrayList;
            }
        } else {
            shoppingStepInputField = null;
        }
        return new Pair<>(shoppingStepInputField, objectRef.f160328d);
    }

    /* renamed from: d */
    public static final ShoppingStepInputField m60036d(ShoppingStepInputField shoppingStepInputField, StepInputSelection stepInputSelection) {
        return ShoppingStepInputField.m275890b(shoppingStepInputField, null, null, null, Intrinsics.m123810e(shoppingStepInputField.getStepInputId(), stepInputSelection.getField().getStepInputId()) ? stepInputSelection.getField().getStepInput() : shoppingStepInputField.getStepInput(), null, null, null, 119, null);
    }
}
