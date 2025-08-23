package defpackage;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p485oo.ExperimentalAccessibilityNode;
import p485oo.ExperimentalComponent;
import p485oo.ExperimentalMetadata;
import p485oo.RandomAccessOneContentResponse;
import y12.AccessibilityNode;
import z12.C86504a;
import z12.C86519p;

/* compiled from: MetadataMapper.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0001*\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Loo/h0$b;", "Ly12/i0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Loo/h0$b;)Ly12/i0;", "Loo/j4$b;", "b", "(Loo/j4$b;)Ly12/i0;", "fast-track_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: a0 */
/* loaded from: classes2.dex */
public final class C0004a0 {
    @NotNull
    /* renamed from: a */
    public static final y12.Metadata m3a(@NotNull ExperimentalComponent.Metadata metadata) {
        ArrayList arrayList;
        ExperimentalAccessibilityNode experimentalAccessibilityNode;
        Intrinsics.checkNotNullParameter(metadata, "<this>");
        String id4 = metadata.getExperimentalMetadata().getId();
        String name = metadata.getExperimentalMetadata().getName();
        List<ExperimentalMetadata.SignalEvent> listM181465d = metadata.getExperimentalMetadata().m181465d();
        AccessibilityNode accessibilityNodeM271454a = null;
        if (listM181465d != null) {
            List<ExperimentalMetadata.SignalEvent> list = listM181465d;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(C86519p.m271525a((ExperimentalMetadata.SignalEvent) it.next()));
            }
        } else {
            arrayList = null;
        }
        ExperimentalMetadata.AccessibilityNode accessibilityNode = metadata.getExperimentalMetadata().getAccessibilityNode();
        if (accessibilityNode != null && (experimentalAccessibilityNode = accessibilityNode.getExperimentalAccessibilityNode()) != null) {
            accessibilityNodeM271454a = C86504a.m271454a(experimentalAccessibilityNode);
        }
        return new y12.Metadata(id4, name, arrayList, accessibilityNodeM271454a);
    }

    @NotNull
    /* renamed from: b */
    public static final y12.Metadata m4b(@NotNull RandomAccessOneContentResponse.Metadata metadata) {
        ArrayList arrayList;
        ExperimentalAccessibilityNode experimentalAccessibilityNode;
        Intrinsics.checkNotNullParameter(metadata, "<this>");
        String id4 = metadata.getExperimentalMetadata().getId();
        String name = metadata.getExperimentalMetadata().getName();
        List<ExperimentalMetadata.SignalEvent> listM181465d = metadata.getExperimentalMetadata().m181465d();
        AccessibilityNode accessibilityNodeM271454a = null;
        if (listM181465d != null) {
            List<ExperimentalMetadata.SignalEvent> list = listM181465d;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(C86519p.m271525a((ExperimentalMetadata.SignalEvent) it.next()));
            }
        } else {
            arrayList = null;
        }
        ExperimentalMetadata.AccessibilityNode accessibilityNode = metadata.getExperimentalMetadata().getAccessibilityNode();
        if (accessibilityNode != null && (experimentalAccessibilityNode = accessibilityNode.getExperimentalAccessibilityNode()) != null) {
            accessibilityNodeM271454a = C86504a.m271454a(experimentalAccessibilityNode);
        }
        return new y12.Metadata(id4, name, arrayList, accessibilityNodeM271454a);
    }
}
