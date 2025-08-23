package com.expedia.bookings.storefront;

import com.expedia.bookings.androidcommon.uilistitem.StorefrontItem;
import com.expedia.bookings.storefront.sheets.StorefrontSheetItem;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.StateProperty;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41081x;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StorefrontState.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\"\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 42\u00020\u0001:\u00014B\u008d\u0001\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u000f¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u0015\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bHÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\t\u0010&\u001a\u00020\u000fHÆ\u0003J\t\u0010'\u001a\u00020\u000fHÆ\u0003J\t\u0010(\u001a\u00020\u000fHÆ\u0003J\t\u0010)\u001a\u00020\u000fHÆ\u0003J\t\u0010*\u001a\u00020\u000fHÆ\u0003J\t\u0010+\u001a\u00020\u000fHÆ\u0003J\t\u0010,\u001a\u00020\u000fHÆ\u0003J\t\u0010-\u001a\u00020\u000fHÆ\u0003J\u009f\u0001\u0010.\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u000f2\b\b\u0002\u0010\u0014\u001a\u00020\u000f2\b\b\u0002\u0010\u0015\u001a\u00020\u000f2\b\b\u0002\u0010\u0016\u001a\u00020\u000fHÆ\u0001J\u0013\u0010/\u001a\u00020\u000f2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u000202HÖ\u0001J\t\u00103\u001a\u00020\tHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010 R\u0011\u0010\u0010\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010 R\u0011\u0010\u0011\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010 R\u0011\u0010\u0012\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0011\u0010\u0013\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010 R\u0011\u0010\u0014\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010 R\u0011\u0010\u0015\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010 R\u0011\u0010\u0016\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010 ¨\u00065"}, m122960d2 = {"Lcom/expedia/bookings/storefront/StorefrontState;", "", "listItems", "", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "listSheets", "Lcom/expedia/bookings/storefront/sheets/StorefrontSheetItem;", "mojoSheets", "", "", "Lcom/expediagroup/ui/platform/mojo/protocol/model/Element;", "mojoLocalStateProperties", "", "Lcom/expediagroup/ui/platform/mojo/protocol/model/StateProperty;", "isTablet", "", "isFabVisible", "isBottomLoaderVisible", "useLazyColumn", "isTravelerChatEnabled", "isAIAgentFABEnabled", "isTemplateAPIEnabled", "isVrboCatRecsSequence", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/Set;ZZZZZZZZ)V", "getListItems", "()Ljava/util/List;", "getListSheets", "getMojoSheets", "()Ljava/util/Map;", "getMojoLocalStateProperties", "()Ljava/util/Set;", "()Z", "getUseLazyColumn", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class StorefrontState {
    private final boolean isAIAgentFABEnabled;
    private final boolean isBottomLoaderVisible;
    private final boolean isFabVisible;
    private final boolean isTablet;
    private final boolean isTemplateAPIEnabled;
    private final boolean isTravelerChatEnabled;
    private final boolean isVrboCatRecsSequence;

    @NotNull
    private final List<StorefrontItem> listItems;

    @NotNull
    private final List<StorefrontSheetItem> listSheets;

    @NotNull
    private final Set<StateProperty> mojoLocalStateProperties;

    @NotNull
    private final Map<String, Element> mojoSheets;
    private final boolean useLazyColumn;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private static final StorefrontState EMPTY = new StorefrontState(C41063f.m123527n(), C41063f.m123527n(), new LinkedHashMap(), C41081x.m123629e(), false, false, false, false, false, false, false, false, 3200, null);

    /* compiled from: StorefrontState.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/storefront/StorefrontState$Companion;", "", "<init>", "()V", "EMPTY", "Lcom/expedia/bookings/storefront/StorefrontState;", "getEMPTY", "()Lcom/expedia/bookings/storefront/StorefrontState;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final StorefrontState getEMPTY() {
            return StorefrontState.EMPTY;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StorefrontState(@NotNull List<? extends StorefrontItem> listItems, @NotNull List<? extends StorefrontSheetItem> listSheets, @NotNull Map<String, ? extends Element> mojoSheets, @NotNull Set<? extends StateProperty> mojoLocalStateProperties, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z24, boolean z25) {
        Intrinsics.checkNotNullParameter(listItems, "listItems");
        Intrinsics.checkNotNullParameter(listSheets, "listSheets");
        Intrinsics.checkNotNullParameter(mojoSheets, "mojoSheets");
        Intrinsics.checkNotNullParameter(mojoLocalStateProperties, "mojoLocalStateProperties");
        this.listItems = listItems;
        this.listSheets = listSheets;
        this.mojoSheets = mojoSheets;
        this.mojoLocalStateProperties = mojoLocalStateProperties;
        this.isTablet = z14;
        this.isFabVisible = z15;
        this.isBottomLoaderVisible = z16;
        this.useLazyColumn = z17;
        this.isTravelerChatEnabled = z18;
        this.isAIAgentFABEnabled = z19;
        this.isTemplateAPIEnabled = z24;
        this.isVrboCatRecsSequence = z25;
    }

    public static /* synthetic */ StorefrontState copy$default(StorefrontState storefrontState, List list, List list2, Map map, Set set, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z24, boolean z25, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = storefrontState.listItems;
        }
        if ((i14 & 2) != 0) {
            list2 = storefrontState.listSheets;
        }
        if ((i14 & 4) != 0) {
            map = storefrontState.mojoSheets;
        }
        if ((i14 & 8) != 0) {
            set = storefrontState.mojoLocalStateProperties;
        }
        if ((i14 & 16) != 0) {
            z14 = storefrontState.isTablet;
        }
        if ((i14 & 32) != 0) {
            z15 = storefrontState.isFabVisible;
        }
        if ((i14 & 64) != 0) {
            z16 = storefrontState.isBottomLoaderVisible;
        }
        if ((i14 & 128) != 0) {
            z17 = storefrontState.useLazyColumn;
        }
        if ((i14 & 256) != 0) {
            z18 = storefrontState.isTravelerChatEnabled;
        }
        if ((i14 & 512) != 0) {
            z19 = storefrontState.isAIAgentFABEnabled;
        }
        if ((i14 & 1024) != 0) {
            z24 = storefrontState.isTemplateAPIEnabled;
        }
        if ((i14 & 2048) != 0) {
            z25 = storefrontState.isVrboCatRecsSequence;
        }
        boolean z26 = z24;
        boolean z27 = z25;
        boolean z28 = z18;
        boolean z29 = z19;
        boolean z34 = z16;
        boolean z35 = z17;
        boolean z36 = z14;
        boolean z37 = z15;
        return storefrontState.copy(list, list2, map, set, z36, z37, z34, z35, z28, z29, z26, z27);
    }

    @NotNull
    public final List<StorefrontItem> component1() {
        return this.listItems;
    }

    /* renamed from: component10, reason: from getter */
    public final boolean getIsAIAgentFABEnabled() {
        return this.isAIAgentFABEnabled;
    }

    /* renamed from: component11, reason: from getter */
    public final boolean getIsTemplateAPIEnabled() {
        return this.isTemplateAPIEnabled;
    }

    /* renamed from: component12, reason: from getter */
    public final boolean getIsVrboCatRecsSequence() {
        return this.isVrboCatRecsSequence;
    }

    @NotNull
    public final List<StorefrontSheetItem> component2() {
        return this.listSheets;
    }

    @NotNull
    public final Map<String, Element> component3() {
        return this.mojoSheets;
    }

    @NotNull
    public final Set<StateProperty> component4() {
        return this.mojoLocalStateProperties;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getIsTablet() {
        return this.isTablet;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getIsFabVisible() {
        return this.isFabVisible;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getIsBottomLoaderVisible() {
        return this.isBottomLoaderVisible;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getUseLazyColumn() {
        return this.useLazyColumn;
    }

    /* renamed from: component9, reason: from getter */
    public final boolean getIsTravelerChatEnabled() {
        return this.isTravelerChatEnabled;
    }

    @NotNull
    public final StorefrontState copy(@NotNull List<? extends StorefrontItem> listItems, @NotNull List<? extends StorefrontSheetItem> listSheets, @NotNull Map<String, ? extends Element> mojoSheets, @NotNull Set<? extends StateProperty> mojoLocalStateProperties, boolean isTablet, boolean isFabVisible, boolean isBottomLoaderVisible, boolean useLazyColumn, boolean isTravelerChatEnabled, boolean isAIAgentFABEnabled, boolean isTemplateAPIEnabled, boolean isVrboCatRecsSequence) {
        Intrinsics.checkNotNullParameter(listItems, "listItems");
        Intrinsics.checkNotNullParameter(listSheets, "listSheets");
        Intrinsics.checkNotNullParameter(mojoSheets, "mojoSheets");
        Intrinsics.checkNotNullParameter(mojoLocalStateProperties, "mojoLocalStateProperties");
        return new StorefrontState(listItems, listSheets, mojoSheets, mojoLocalStateProperties, isTablet, isFabVisible, isBottomLoaderVisible, useLazyColumn, isTravelerChatEnabled, isAIAgentFABEnabled, isTemplateAPIEnabled, isVrboCatRecsSequence);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StorefrontState)) {
            return false;
        }
        StorefrontState storefrontState = (StorefrontState) other;
        return Intrinsics.m123810e(this.listItems, storefrontState.listItems) && Intrinsics.m123810e(this.listSheets, storefrontState.listSheets) && Intrinsics.m123810e(this.mojoSheets, storefrontState.mojoSheets) && Intrinsics.m123810e(this.mojoLocalStateProperties, storefrontState.mojoLocalStateProperties) && this.isTablet == storefrontState.isTablet && this.isFabVisible == storefrontState.isFabVisible && this.isBottomLoaderVisible == storefrontState.isBottomLoaderVisible && this.useLazyColumn == storefrontState.useLazyColumn && this.isTravelerChatEnabled == storefrontState.isTravelerChatEnabled && this.isAIAgentFABEnabled == storefrontState.isAIAgentFABEnabled && this.isTemplateAPIEnabled == storefrontState.isTemplateAPIEnabled && this.isVrboCatRecsSequence == storefrontState.isVrboCatRecsSequence;
    }

    @NotNull
    public final List<StorefrontItem> getListItems() {
        return this.listItems;
    }

    @NotNull
    public final List<StorefrontSheetItem> getListSheets() {
        return this.listSheets;
    }

    @NotNull
    public final Set<StateProperty> getMojoLocalStateProperties() {
        return this.mojoLocalStateProperties;
    }

    @NotNull
    public final Map<String, Element> getMojoSheets() {
        return this.mojoSheets;
    }

    public final boolean getUseLazyColumn() {
        return this.useLazyColumn;
    }

    public int hashCode() {
        return (((((((((((((((((((((this.listItems.hashCode() * 31) + this.listSheets.hashCode()) * 31) + this.mojoSheets.hashCode()) * 31) + this.mojoLocalStateProperties.hashCode()) * 31) + Boolean.hashCode(this.isTablet)) * 31) + Boolean.hashCode(this.isFabVisible)) * 31) + Boolean.hashCode(this.isBottomLoaderVisible)) * 31) + Boolean.hashCode(this.useLazyColumn)) * 31) + Boolean.hashCode(this.isTravelerChatEnabled)) * 31) + Boolean.hashCode(this.isAIAgentFABEnabled)) * 31) + Boolean.hashCode(this.isTemplateAPIEnabled)) * 31) + Boolean.hashCode(this.isVrboCatRecsSequence);
    }

    public final boolean isAIAgentFABEnabled() {
        return this.isAIAgentFABEnabled;
    }

    public final boolean isBottomLoaderVisible() {
        return this.isBottomLoaderVisible;
    }

    public final boolean isFabVisible() {
        return this.isFabVisible;
    }

    public final boolean isTablet() {
        return this.isTablet;
    }

    public final boolean isTemplateAPIEnabled() {
        return this.isTemplateAPIEnabled;
    }

    public final boolean isTravelerChatEnabled() {
        return this.isTravelerChatEnabled;
    }

    public final boolean isVrboCatRecsSequence() {
        return this.isVrboCatRecsSequence;
    }

    @NotNull
    public String toString() {
        return "StorefrontState(listItems=" + this.listItems + ", listSheets=" + this.listSheets + ", mojoSheets=" + this.mojoSheets + ", mojoLocalStateProperties=" + this.mojoLocalStateProperties + ", isTablet=" + this.isTablet + ", isFabVisible=" + this.isFabVisible + ", isBottomLoaderVisible=" + this.isBottomLoaderVisible + ", useLazyColumn=" + this.useLazyColumn + ", isTravelerChatEnabled=" + this.isTravelerChatEnabled + ", isAIAgentFABEnabled=" + this.isAIAgentFABEnabled + ", isTemplateAPIEnabled=" + this.isTemplateAPIEnabled + ", isVrboCatRecsSequence=" + this.isVrboCatRecsSequence + ")";
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ StorefrontState(java.util.List r16, java.util.List r17, java.util.Map r18, java.util.Set r19, boolean r20, boolean r21, boolean r22, boolean r23, boolean r24, boolean r25, boolean r26, boolean r27, int r28, kotlin.jvm.internal.DefaultConstructorMarker r29) {
        /*
            r15 = this;
            r0 = r28
            r1 = r0 & 128(0x80, float:1.794E-43)
            if (r1 == 0) goto L9
            r1 = 1
            r10 = r1
            goto Lb
        L9:
            r10 = r23
        Lb:
            r1 = r0 & 512(0x200, float:7.175E-43)
            r2 = 0
            if (r1 == 0) goto L12
            r12 = r2
            goto L14
        L12:
            r12 = r25
        L14:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L1a
            r13 = r2
            goto L1c
        L1a:
            r13 = r26
        L1c:
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L33
            r14 = r2
            r3 = r16
            r4 = r17
            r5 = r18
            r6 = r19
            r7 = r20
            r8 = r21
            r9 = r22
            r11 = r24
            r2 = r15
            goto L46
        L33:
            r14 = r27
            r2 = r15
            r3 = r16
            r4 = r17
            r5 = r18
            r6 = r19
            r7 = r20
            r8 = r21
            r9 = r22
            r11 = r24
        L46:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.storefront.StorefrontState.<init>(java.util.List, java.util.List, java.util.Map, java.util.Set, boolean, boolean, boolean, boolean, boolean, boolean, boolean, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
