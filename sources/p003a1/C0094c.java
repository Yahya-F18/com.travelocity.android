package p003a1;

import android.util.Log;
import android.util.SparseArray;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;

/* compiled from: AndroidAutofill.android.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a!\u0010\t\u001a\u00020\u0003*\u00020\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"La1/a;", "Landroid/view/ViewStructure;", "root", "", "b", "(La1/a;Landroid/view/ViewStructure;)V", "Landroid/util/SparseArray;", "Landroid/view/autofill/AutofillValue;", "values", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(La1/a;Landroid/util/SparseArray;)V", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: a1.c */
/* loaded from: classes.dex */
public final class C0094c {
    /* renamed from: a */
    public static final void m263a(@NotNull C0092a c0092a, @NotNull SparseArray<AutofillValue> sparseArray) {
        int size = sparseArray.size();
        for (int i14 = 0; i14 < size; i14++) {
            int iKeyAt = sparseArray.keyAt(i14);
            AutofillValue autofillValue = sparseArray.get(iKeyAt);
            C0097f c0097f = C0097f.f404a;
            if (c0097f.m272d(autofillValue)) {
                c0092a.getAutofillTree().m290b(iKeyAt, c0097f.m277i(autofillValue).toString());
            } else {
                if (c0097f.m270b(autofillValue)) {
                    throw new NotImplementedError("An operation is not implemented: b/138604541: Add onFill() callback for date");
                }
                if (c0097f.m271c(autofillValue)) {
                    throw new NotImplementedError("An operation is not implemented: b/138604541: Add onFill() callback for list");
                }
                if (c0097f.m273e(autofillValue)) {
                    throw new NotImplementedError("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                }
            }
        }
    }

    /* renamed from: b */
    public static final void m264b(@NotNull C0092a c0092a, @NotNull ViewStructure viewStructure) {
        int iM265a = C0096e.f403a.m265a(viewStructure, c0092a.getAutofillTree().m289a().size());
        for (Map.Entry<Integer, C0099h> entry : c0092a.getAutofillTree().m289a().entrySet()) {
            int iIntValue = entry.getKey().intValue();
            C0099h value = entry.getValue();
            C0096e c0096e = C0096e.f403a;
            ViewStructure viewStructureM266b = c0096e.m266b(viewStructure, iM265a);
            if (viewStructureM266b != null) {
                C0097f c0097f = C0097f.f404a;
                AutofillId autofillIdM269a = c0097f.m269a(viewStructure);
                Intrinsics.m123812g(autofillIdM269a);
                c0097f.m275g(viewStructureM266b, autofillIdM269a, iIntValue);
                c0096e.m268d(viewStructureM266b, iIntValue, c0092a.getView().getContext().getPackageName(), null, null);
                c0097f.m276h(viewStructureM266b, C0102k.INSTANCE.m299a());
                List<EnumC0101j> listM282c = value.m282c();
                ArrayList arrayList = new ArrayList(listM282c.size());
                int size = listM282c.size();
                for (int i14 = 0; i14 < size; i14++) {
                    arrayList.add(C0093b.m262a(listM282c.get(i14)));
                }
                c0097f.m274f(viewStructureM266b, (String[]) arrayList.toArray(new String[0]));
                C21063i boundingBox = value.getBoundingBox();
                if (boundingBox == null) {
                    Log.w("Autofill Warning", "Bounding box not set.\n                        Did you call perform autofillTree before the component was positioned? ");
                } else {
                    int iRound = Math.round(boundingBox.m61930o());
                    int iRound2 = Math.round(boundingBox.m61933r());
                    int iRound3 = Math.round(boundingBox.m61931p());
                    C0096e.f403a.m267c(viewStructureM266b, iRound, iRound2, 0, 0, iRound3 - iRound, Math.round(boundingBox.m61924i()) - iRound2);
                }
            }
            iM265a++;
        }
    }
}
