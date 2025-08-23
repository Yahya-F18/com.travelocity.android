package p687w;

import android.content.ClipData;
import android.content.ClipDescription;
import androidx.compose.p019ui.platform.C3486k;
import androidx.compose.p019ui.platform.C3550y0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TransferableContent.android.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a)\u0010\u0005\u001a\u0004\u0018\u00010\u0000*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\t\u001a\u0004\u0018\u00010\b*\u00020\u0007H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lw/f;", "Lkotlin/Function1;", "Landroid/content/ClipData$Item;", "", "predicate", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lw/f;Lkotlin/jvm/functions/Function1;)Lw/f;", "Landroidx/compose/ui/platform/y0;", "", "b", "(Landroidx/compose/ui/platform/y0;)Ljava/lang/String;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: w.g */
/* loaded from: classes.dex */
public final class C78646g {
    /* renamed from: a */
    public static final C78645f m246990a(@NotNull C78645f c78645f, @NotNull Function1<? super ClipData.Item, Boolean> function1) {
        ClipData clipData = c78645f.getClipEntry().getClipData();
        if (clipData.getItemCount() != 1) {
            int itemCount = clipData.getItemCount();
            ArrayList arrayList = null;
            for (int i14 = 0; i14 < itemCount; i14++) {
                ClipData.Item itemAt = clipData.getItemAt(i14);
                if (!function1.invoke(itemAt).booleanValue()) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(itemAt);
                }
            }
            if (arrayList == null || arrayList.isEmpty()) {
                return null;
            }
            if (arrayList.size() != clipData.getItemCount()) {
                ClipDescription clipDescription = new ClipDescription(c78645f.getClipMetadata().getClipDescription());
                ClipData clipData2 = new ClipData(clipDescription, (ClipData.Item) CollectionsKt.m123361v0(arrayList));
                int size = arrayList.size();
                for (int i15 = 1; i15 < size; i15++) {
                    clipData2.addItem((ClipData.Item) arrayList.get(i15));
                }
                return new C78645f(C3486k.m15100c(clipData2), C3486k.m15101d(clipDescription), c78645f.getSource(), c78645f.getPlatformTransferableContent(), null);
            }
        } else if (function1.invoke(clipData.getItemAt(0)).booleanValue()) {
            return null;
        }
        return c78645f;
    }

    /* renamed from: b */
    public static final String m246991b(@NotNull C3550y0 c3550y0) {
        int itemCount = c3550y0.getClipData().getItemCount();
        boolean z14 = false;
        for (int i14 = 0; i14 < itemCount; i14++) {
            z14 = z14 || c3550y0.getClipData().getItemAt(i14).getText() != null;
        }
        if (!z14) {
            return null;
        }
        StringBuilder sb4 = new StringBuilder();
        int itemCount2 = c3550y0.getClipData().getItemCount();
        boolean z15 = false;
        for (int i15 = 0; i15 < itemCount2; i15++) {
            CharSequence text = c3550y0.getClipData().getItemAt(i15).getText();
            if (text != null) {
                if (z15) {
                    sb4.append("\n");
                }
                sb4.append(text);
                z15 = true;
            }
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
