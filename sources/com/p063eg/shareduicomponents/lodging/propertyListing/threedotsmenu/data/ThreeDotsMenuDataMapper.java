package com.p063eg.shareduicomponents.lodging.propertyListing.threedotsmenu.data;

import com.google.gson.C19427e;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ThreeDotsMenu.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u0004\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/eg/shareduicomponents/lodging/propertyListing/threedotsmenu/data/ThreeDotsMenuDataMapper;", "", "<init>", "()V", "", "Loy/c1$y0;", "data", "Lcom/eg/shareduicomponents/lodging/propertyListing/threedotsmenu/data/ThreeDotsMenu;", "mapThreeDotsMenu", "(Ljava/util/List;)Lcom/eg/shareduicomponents/lodging/propertyListing/threedotsmenu/data/ThreeDotsMenu;", "Lcom/google/gson/e;", "gson", "Lcom/google/gson/e;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes19.dex */
public final class ThreeDotsMenuDataMapper {

    @NotNull
    public static final ThreeDotsMenuDataMapper INSTANCE = new ThreeDotsMenuDataMapper();

    @NotNull
    private static final C19427e gson = new C19427e();
    public static final int $stable = 8;

    private ThreeDotsMenuDataMapper() {
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.p063eg.shareduicomponents.lodging.propertyListing.threedotsmenu.data.ThreeDotsMenu mapThreeDotsMenu(java.util.List<p497oy.LodgingCard.TnlField> r9) {
        /*
            r8 = this;
            r8 = 0
            if (r9 == 0) goto L37
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.Iterator r9 = r9.iterator()
        L9:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L27
            java.lang.Object r0 = r9.next()
            r1 = r0
            oy.c1$y0 r1 = (p497oy.LodgingCard.TnlField) r1
            oy.c1$g0 r1 = r1.getOnGraphQLPair()
            java.lang.String r1 = r1.getKey()
            java.lang.String r2 = "three_dots_menu"
            boolean r1 = kotlin.jvm.internal.Intrinsics.m123810e(r1, r2)
            if (r1 == 0) goto L9
            goto L28
        L27:
            r0 = r8
        L28:
            oy.c1$y0 r0 = (p497oy.LodgingCard.TnlField) r0
            if (r0 == 0) goto L37
            oy.c1$g0 r9 = r0.getOnGraphQLPair()
            if (r9 == 0) goto L37
            java.lang.String r9 = r9.getValue()
            goto L38
        L37:
            r9 = r8
        L38:
            if (r9 == 0) goto L47
            com.google.gson.e r0 = com.p063eg.shareduicomponents.lodging.propertyListing.threedotsmenu.data.ThreeDotsMenuDataMapper.gson     // Catch: com.google.gson.JsonSyntaxException -> L45
            java.lang.Class<com.eg.shareduicomponents.lodging.propertyListing.threedotsmenu.data.ThreeDotsMenu> r1 = com.p063eg.shareduicomponents.lodging.propertyListing.threedotsmenu.data.ThreeDotsMenu.class
            java.lang.Object r9 = r0.m53906l(r9, r1)     // Catch: com.google.gson.JsonSyntaxException -> L45
            com.eg.shareduicomponents.lodging.propertyListing.threedotsmenu.data.ThreeDotsMenu r9 = (com.p063eg.shareduicomponents.lodging.propertyListing.threedotsmenu.data.ThreeDotsMenu) r9     // Catch: com.google.gson.JsonSyntaxException -> L45
            goto L48
        L45:
            r0 = r8
            goto L49
        L47:
            r9 = r8
        L48:
            r0 = r9
        L49:
            if (r0 == 0) goto L65
            java.util.List r8 = r0.getItems()
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            com.eg.shareduicomponents.lodging.propertyListing.threedotsmenu.data.ThreeDotsMenuDataMapper$mapThreeDotsMenu$$inlined$sortedBy$1 r9 = new com.eg.shareduicomponents.lodging.propertyListing.threedotsmenu.data.ThreeDotsMenuDataMapper$mapThreeDotsMenu$$inlined$sortedBy$1
            r9.<init>()
            java.util.List r5 = kotlin.collections.CollectionsKt.m123330f1(r8, r9)
            r6 = 15
            r7 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            com.eg.shareduicomponents.lodging.propertyListing.threedotsmenu.data.ThreeDotsMenu r8 = com.p063eg.shareduicomponents.lodging.propertyListing.threedotsmenu.data.ThreeDotsMenu.copy$default(r0, r1, r2, r3, r4, r5, r6, r7)
        L65:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.lodging.propertyListing.threedotsmenu.data.ThreeDotsMenuDataMapper.mapThreeDotsMenu(java.util.List):com.eg.shareduicomponents.lodging.propertyListing.threedotsmenu.data.ThreeDotsMenu");
    }
}
