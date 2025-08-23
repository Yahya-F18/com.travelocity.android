package com.expedia.bookings.launch.sectionheader;

import com.expedia.bookings.androidcommon.searchentry.GlobalNavLobProvider;
import com.expedia.bookings.data.LobInfo;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: LobInfoProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/launch/sectionheader/LobInfoProviderImpl;", "Lcom/expedia/bookings/launch/sectionheader/LobInfoProvider;", "lobProvider", "Lcom/expedia/bookings/androidcommon/searchentry/GlobalNavLobProvider;", "<init>", "(Lcom/expedia/bookings/androidcommon/searchentry/GlobalNavLobProvider;)V", "lobs", "", "Lcom/expedia/bookings/data/LobInfo;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class LobInfoProviderImpl implements LobInfoProvider {
    public static final int $stable = 8;

    @NotNull
    private final GlobalNavLobProvider lobProvider;

    /* compiled from: LobInfoProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LineOfBusiness.values().length];
            try {
                iArr[LineOfBusiness.FLIGHTS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LineOfBusiness.HOTELS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LineOfBusiness.CARS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LineOfBusiness.f48938LX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LineOfBusiness.PACKAGES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[LineOfBusiness.CRUISE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public LobInfoProviderImpl(@NotNull GlobalNavLobProvider lobProvider) {
        Intrinsics.checkNotNullParameter(lobProvider, "lobProvider");
        this.lobProvider = lobProvider;
    }

    @Override // com.expedia.bookings.launch.sectionheader.LobInfoProvider
    @NotNull
    public List<LobInfo> lobs() {
        LobInfo lobInfo;
        List<LineOfBusiness> listLobs = this.lobProvider.lobs();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listLobs, 10));
        for (LineOfBusiness lineOfBusiness : listLobs) {
            switch (WhenMappings.$EnumSwitchMapping$0[lineOfBusiness.ordinal()]) {
                case 1:
                    lobInfo = LobInfo.FLIGHTS;
                    break;
                case 2:
                    lobInfo = LobInfo.STAYS;
                    break;
                case 3:
                    lobInfo = LobInfo.CARS;
                    break;
                case 4:
                    lobInfo = LobInfo.ACTIVITIES;
                    break;
                case 5:
                    lobInfo = LobInfo.PACKAGES;
                    break;
                case 6:
                    lobInfo = LobInfo.CRUISE;
                    break;
                default:
                    throw new IllegalStateException("LOB: " + lineOfBusiness + " not used from global nav");
            }
            arrayList.add(lobInfo);
        }
        return arrayList;
    }
}
