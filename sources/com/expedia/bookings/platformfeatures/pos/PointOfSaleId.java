package com.expedia.bookings.platformfeatures.pos;

import com.expedia.bookings.utils.Constants;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PointOfSaleId.kt */
@Metadata(m122959d1 = {"\u0000\u0013\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0003\b\u0080\u0001\b\u0086\u0081\u0002\u0018\u0000 \u0082\u00012\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u0082\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bKj\u0002\bLj\u0002\bMj\u0002\bNj\u0002\bOj\u0002\bPj\u0002\bQj\u0002\bRj\u0002\bSj\u0002\bTj\u0002\bUj\u0002\bVj\u0002\bWj\u0002\bXj\u0002\bYj\u0002\bZj\u0002\b[j\u0002\b\\j\u0002\b]j\u0002\b^j\u0002\b_j\u0002\b`j\u0002\baj\u0002\bbj\u0002\bcj\u0002\bdj\u0002\bej\u0002\bfj\u0002\bgj\u0002\bhj\u0002\bij\u0002\bjj\u0002\bkj\u0002\blj\u0002\bmj\u0002\bnj\u0002\boj\u0002\bpj\u0002\bqj\u0002\brj\u0002\bsj\u0002\btj\u0002\buj\u0002\bvj\u0002\bwj\u0002\bxj\u0002\byj\u0002\bzj\u0002\b{j\u0002\b|j\u0002\b}j\u0002\b~j\u0002\b\u007fj\u0003\b\u0080\u0001j\u0003\b\u0081\u0001¨\u0006\u0083\u0001"}, m122960d2 = {"Lcom/expedia/bookings/platformfeatures/pos/PointOfSaleId;", "", "id", "", "<init>", "(Ljava/lang/String;II)V", "getId", "()I", "UNKNOWN", "ARGENTINA", "AUSTRIA", "AUSTRALIA", "BELGIUM", "BRAZIL", "CANADA", "GERMANY", "DENMARK", "SPAIN", "FRANCE", "HONG_KONG", "INDONESIA", "IRELAND", "INDIA", "ITALY", "JAPAN", "SOUTH_KOREA", "MEXICO", "MALAYSIA", "NETHERLANDS", "NORWAY", "NEW_ZEALND", "PHILIPPINES", "SWEDEN", "SINGAPORE", "THAILAND", "TAIWAN", "UNITED_KINGDOM", "UNITED_STATES", "VIETNAM", "SWITZERLAND", "FINLAND", "UNITED_ARAB_EMIRATES", "SAUDI_ARABIA", "TRAVELOCITY", "TRAVELOCITY_CA", "WOTIF", "WOTIF_NZ", "LASTMINUTE", "LASTMINUTE_NZ", "ORBITZ", "CHEAPTICKETS", "EBOOKERS_UNITED_KINGDOM", "EBOOKERS_SWITZERLAND", "EBOOKERS_FINLAND", "EBOOKERS_GERMANY", "EBOOKERS_IRELAND", "EBOOKERS_FRANCE", "MRJET_SWEDEN", "CARRENTALS_US", "HCOM_UNITED_STATES", "HCOM_BRAZIL", "HCOM_AUSTRALIA", "HCOM_GERMANY", "HCOM_DENMARK", "HCOM_SPAIN", "HCOM_FINLAND", "HCOM_FRANCE", "HCOM_INDONESIA", "HCOM_IRELAND", "HCOM_ITALY", "HCOM_NETHERLANDS", "HCOM_PERU", "HCOM_PHILIPPINES", "HCOM_SWEDEN", "HCOM_SINGAPORE", "HCOM_UNITED_KINGDOM", "HCOM_REST_OF_EUROPE", "HCOM_AUSTRIA", "HCOM_CANADA", "HCOM_MEXICO", "HCOM_ARGENTINA", "HCOM_SWITZERLAND", "HCOM_COLOMBIA", "HCOM_HONG_KONG", "HCOM_INDIA", "HCOM_JAPAN", "HCOM_NEW_ZEALAND", "HCOM_BELGIUM", "HCOM_CHINA", "HCOM_NORWAY", "HCOM_CHILE", "HCOM_THAILAND", "HCOM_MALAYSIA", "HCOM_SOUTH_KOREA", "HCOM_VIETNAM", "HCOM_TAIWAN", "HCOM_HUNGARY", "HCOM_PORTUGAL", "HCOM_GREECE", "HCOM_TURKEY", "HCOM_ICELAND", "HCOM_SOUTH_AFRICA", "HCOM_LATAM", "HCOM_REST_OF_ASIA", "HCOM_MIDDLE_EAST_AND_AFRICA", "HCOM_UNITED_ARAB_EMIRATES", "VRBO_UNITED_STATES", "HOMEAWAY_BOOKABACH", "HOMEAWAY_STAYZ", "HOMEAWAY_FEWO", "HOMEAWAY_AU", "HOMEAWAY_NZ", "HOMEAWAY_MX", "HOMEAWAY_CA", "HOMEAWAY_CAFR", "HOMEAWAY_SE", "HOMEAWAY_DK", "HOMEAWAY_NO", "HOMEAWAY_IT", "HOMEAWAY_ES", "HOMEAWAY_PT", "HOMEAWAY_BR", "HOMEAWAY_SG", "HOMEAWAY_JP", "HOMEAWAY_FI", "HOMEAWAY_AT", "HOMEAWAY_UK", "HOMEAWAY_NL", "HOMEAWAY_ABRITEL", "HOMEAWAY_GR", "Companion", "PlatformFeatures_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PointOfSaleId {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PointOfSaleId[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    private static HashMap<Integer, PointOfSaleId> sIdToPOS;
    private final int id;
    public static final PointOfSaleId UNKNOWN = new PointOfSaleId("UNKNOWN", 0, 0);
    public static final PointOfSaleId ARGENTINA = new PointOfSaleId("ARGENTINA", 1, 1);
    public static final PointOfSaleId AUSTRIA = new PointOfSaleId("AUSTRIA", 2, 2);
    public static final PointOfSaleId AUSTRALIA = new PointOfSaleId("AUSTRALIA", 3, 3);
    public static final PointOfSaleId BELGIUM = new PointOfSaleId("BELGIUM", 4, 4);
    public static final PointOfSaleId BRAZIL = new PointOfSaleId("BRAZIL", 5, 5);
    public static final PointOfSaleId CANADA = new PointOfSaleId("CANADA", 6, 6);
    public static final PointOfSaleId GERMANY = new PointOfSaleId("GERMANY", 7, 7);
    public static final PointOfSaleId DENMARK = new PointOfSaleId("DENMARK", 8, 8);
    public static final PointOfSaleId SPAIN = new PointOfSaleId("SPAIN", 9, 9);
    public static final PointOfSaleId FRANCE = new PointOfSaleId("FRANCE", 10, 10);
    public static final PointOfSaleId HONG_KONG = new PointOfSaleId("HONG_KONG", 11, 11);
    public static final PointOfSaleId INDONESIA = new PointOfSaleId("INDONESIA", 12, 12);
    public static final PointOfSaleId IRELAND = new PointOfSaleId("IRELAND", 13, 13);
    public static final PointOfSaleId INDIA = new PointOfSaleId("INDIA", 14, 14);
    public static final PointOfSaleId ITALY = new PointOfSaleId("ITALY", 15, 15);
    public static final PointOfSaleId JAPAN = new PointOfSaleId("JAPAN", 16, 16);
    public static final PointOfSaleId SOUTH_KOREA = new PointOfSaleId("SOUTH_KOREA", 17, 17);
    public static final PointOfSaleId MEXICO = new PointOfSaleId("MEXICO", 18, 18);
    public static final PointOfSaleId MALAYSIA = new PointOfSaleId("MALAYSIA", 19, 19);
    public static final PointOfSaleId NETHERLANDS = new PointOfSaleId("NETHERLANDS", 20, 20);
    public static final PointOfSaleId NORWAY = new PointOfSaleId("NORWAY", 21, 21);
    public static final PointOfSaleId NEW_ZEALND = new PointOfSaleId("NEW_ZEALND", 22, 22);
    public static final PointOfSaleId PHILIPPINES = new PointOfSaleId("PHILIPPINES", 23, 23);
    public static final PointOfSaleId SWEDEN = new PointOfSaleId("SWEDEN", 24, 24);
    public static final PointOfSaleId SINGAPORE = new PointOfSaleId("SINGAPORE", 25, 25);
    public static final PointOfSaleId THAILAND = new PointOfSaleId("THAILAND", 26, 26);
    public static final PointOfSaleId TAIWAN = new PointOfSaleId("TAIWAN", 27, 27);
    public static final PointOfSaleId UNITED_KINGDOM = new PointOfSaleId("UNITED_KINGDOM", 28, 28);
    public static final PointOfSaleId UNITED_STATES = new PointOfSaleId("UNITED_STATES", 29, 29);
    public static final PointOfSaleId VIETNAM = new PointOfSaleId("VIETNAM", 30, 30);
    public static final PointOfSaleId SWITZERLAND = new PointOfSaleId("SWITZERLAND", 31, 32);
    public static final PointOfSaleId FINLAND = new PointOfSaleId("FINLAND", 32, 33);
    public static final PointOfSaleId UNITED_ARAB_EMIRATES = new PointOfSaleId("UNITED_ARAB_EMIRATES", 33, 34);
    public static final PointOfSaleId SAUDI_ARABIA = new PointOfSaleId("SAUDI_ARABIA", 34, 35);
    public static final PointOfSaleId TRAVELOCITY = new PointOfSaleId("TRAVELOCITY", 35, 80001);
    public static final PointOfSaleId TRAVELOCITY_CA = new PointOfSaleId("TRAVELOCITY_CA", 36, 80004);
    public static final PointOfSaleId WOTIF = new PointOfSaleId("WOTIF", 37, 70125);
    public static final PointOfSaleId WOTIF_NZ = new PointOfSaleId("WOTIF_NZ", 38, 70129);
    public static final PointOfSaleId LASTMINUTE = new PointOfSaleId("LASTMINUTE", 39, 70150);
    public static final PointOfSaleId LASTMINUTE_NZ = new PointOfSaleId("LASTMINUTE_NZ", 40, 70151);
    public static final PointOfSaleId ORBITZ = new PointOfSaleId("ORBITZ", 41, 70201);
    public static final PointOfSaleId CHEAPTICKETS = new PointOfSaleId("CHEAPTICKETS", 42, 70301);
    public static final PointOfSaleId EBOOKERS_UNITED_KINGDOM = new PointOfSaleId("EBOOKERS_UNITED_KINGDOM", 43, 70403);
    public static final PointOfSaleId EBOOKERS_SWITZERLAND = new PointOfSaleId("EBOOKERS_SWITZERLAND", 44, 70472);
    public static final PointOfSaleId EBOOKERS_FINLAND = new PointOfSaleId("EBOOKERS_FINLAND", 45, 70473);
    public static final PointOfSaleId EBOOKERS_GERMANY = new PointOfSaleId("EBOOKERS_GERMANY", 46, 70406);
    public static final PointOfSaleId EBOOKERS_IRELAND = new PointOfSaleId("EBOOKERS_IRELAND", 47, 70463);
    public static final PointOfSaleId EBOOKERS_FRANCE = new PointOfSaleId("EBOOKERS_FRANCE", 48, 70420);
    public static final PointOfSaleId MRJET_SWEDEN = new PointOfSaleId("MRJET_SWEDEN", 49, 70465);
    public static final PointOfSaleId CARRENTALS_US = new PointOfSaleId("CARRENTALS_US", 50, 70801);
    public static final PointOfSaleId HCOM_UNITED_STATES = new PointOfSaleId("HCOM_UNITED_STATES", 51, 300000001);
    public static final PointOfSaleId HCOM_BRAZIL = new PointOfSaleId("HCOM_BRAZIL", 52, 301800003);
    public static final PointOfSaleId HCOM_AUSTRALIA = new PointOfSaleId("HCOM_AUSTRALIA", 53, 300000035);
    public static final PointOfSaleId HCOM_GERMANY = new PointOfSaleId("HCOM_GERMANY", 54, 300000752);
    public static final PointOfSaleId HCOM_DENMARK = new PointOfSaleId("HCOM_DENMARK", 55, 300000013);
    public static final PointOfSaleId HCOM_SPAIN = new PointOfSaleId("HCOM_SPAIN", 56, 300000008);
    public static final PointOfSaleId HCOM_FINLAND = new PointOfSaleId("HCOM_FINLAND", 57, 300000018);
    public static final PointOfSaleId HCOM_FRANCE = new PointOfSaleId("HCOM_FRANCE", 58, 300000010);
    public static final PointOfSaleId HCOM_INDONESIA = new PointOfSaleId("HCOM_INDONESIA", 59, 321200046);
    public static final PointOfSaleId HCOM_IRELAND = new PointOfSaleId("HCOM_IRELAND", 60, 300000019);
    public static final PointOfSaleId HCOM_ITALY = new PointOfSaleId("HCOM_ITALY", 61, 300000007);
    public static final PointOfSaleId HCOM_NETHERLANDS = new PointOfSaleId("HCOM_NETHERLANDS", 62, 300000009);
    public static final PointOfSaleId HCOM_PERU = new PointOfSaleId("HCOM_PERU", 63, 312900003);
    public static final PointOfSaleId HCOM_PHILIPPINES = new PointOfSaleId("HCOM_PHILIPPINES", 64, 300000044);
    public static final PointOfSaleId HCOM_SWEDEN = new PointOfSaleId("HCOM_SWEDEN", 65, 300000011);
    public static final PointOfSaleId HCOM_SINGAPORE = new PointOfSaleId("HCOM_SINGAPORE", 66, 300000040);
    public static final PointOfSaleId HCOM_UNITED_KINGDOM = new PointOfSaleId("HCOM_UNITED_KINGDOM", 67, 300000005);
    public static final PointOfSaleId HCOM_REST_OF_EUROPE = new PointOfSaleId("HCOM_REST_OF_EUROPE", 68, 300000025);
    public static final PointOfSaleId HCOM_AUSTRIA = new PointOfSaleId("HCOM_AUSTRIA", 69, 300000020);
    public static final PointOfSaleId HCOM_CANADA = new PointOfSaleId("HCOM_CANADA", 70, 300000002);
    public static final PointOfSaleId HCOM_MEXICO = new PointOfSaleId("HCOM_MEXICO", 71, 300400003);
    public static final PointOfSaleId HCOM_ARGENTINA = new PointOfSaleId("HCOM_ARGENTINA", 72, 301900003);
    public static final PointOfSaleId HCOM_SWITZERLAND = new PointOfSaleId("HCOM_SWITZERLAND", 73, 300000014);
    public static final PointOfSaleId HCOM_COLOMBIA = new PointOfSaleId("HCOM_COLOMBIA", 74, 312700003);
    public static final PointOfSaleId HCOM_HONG_KONG = new PointOfSaleId("HCOM_HONG_KONG", 75, 300000039);
    public static final PointOfSaleId HCOM_INDIA = new PointOfSaleId("HCOM_INDIA", 76, 300000036);
    public static final PointOfSaleId HCOM_JAPAN = new PointOfSaleId("HCOM_JAPAN", 77, 300000037);
    public static final PointOfSaleId HCOM_NEW_ZEALAND = new PointOfSaleId("HCOM_NEW_ZEALAND", 78, 300000038);
    public static final PointOfSaleId HCOM_BELGIUM = new PointOfSaleId("HCOM_BELGIUM", 79, 300000017);
    public static final PointOfSaleId HCOM_CHINA = new PointOfSaleId("HCOM_CHINA", 80, 300000042);
    public static final PointOfSaleId HCOM_NORWAY = new PointOfSaleId("HCOM_NORWAY", 81, 300000012);
    public static final PointOfSaleId HCOM_CHILE = new PointOfSaleId("HCOM_CHILE", 82, 312800003);
    public static final PointOfSaleId HCOM_THAILAND = new PointOfSaleId("HCOM_THAILAND", 83, 300000046);
    public static final PointOfSaleId HCOM_MALAYSIA = new PointOfSaleId("HCOM_MALAYSIA", 84, 300000043);
    public static final PointOfSaleId HCOM_SOUTH_KOREA = new PointOfSaleId("HCOM_SOUTH_KOREA", 85, 300000041);
    public static final PointOfSaleId HCOM_VIETNAM = new PointOfSaleId("HCOM_VIETNAM", 86, 3213);
    public static final PointOfSaleId HCOM_TAIWAN = new PointOfSaleId("HCOM_TAIWAN", 87, 300000045);
    public static final PointOfSaleId HCOM_HUNGARY = new PointOfSaleId("HCOM_HUNGARY", 88, 300000023);
    public static final PointOfSaleId HCOM_PORTUGAL = new PointOfSaleId("HCOM_PORTUGAL", 89, 300000027);
    public static final PointOfSaleId HCOM_GREECE = new PointOfSaleId("HCOM_GREECE", 90, 300000021);
    public static final PointOfSaleId HCOM_TURKEY = new PointOfSaleId("HCOM_TURKEY", 91, 300000028);
    public static final PointOfSaleId HCOM_ICELAND = new PointOfSaleId("HCOM_ICELAND", 92, 300000024);
    public static final PointOfSaleId HCOM_SOUTH_AFRICA = new PointOfSaleId("HCOM_SOUTH_AFRICA", 93, 300000032);
    public static final PointOfSaleId HCOM_LATAM = new PointOfSaleId("HCOM_LATAM", 94, 300000003);
    public static final PointOfSaleId HCOM_REST_OF_ASIA = new PointOfSaleId("HCOM_REST_OF_ASIA", 95, 300000034);
    public static final PointOfSaleId HCOM_MIDDLE_EAST_AND_AFRICA = new PointOfSaleId("HCOM_MIDDLE_EAST_AND_AFRICA", 96, 310000033);
    public static final PointOfSaleId HCOM_UNITED_ARAB_EMIRATES = new PointOfSaleId("HCOM_UNITED_ARAB_EMIRATES", 97, 300000033);
    public static final PointOfSaleId VRBO_UNITED_STATES = new PointOfSaleId("VRBO_UNITED_STATES", 98, 9001001);
    public static final PointOfSaleId HOMEAWAY_BOOKABACH = new PointOfSaleId("HOMEAWAY_BOOKABACH", 99, 9006043);
    public static final PointOfSaleId HOMEAWAY_STAYZ = new PointOfSaleId("HOMEAWAY_STAYZ", 100, 9005044);
    public static final PointOfSaleId HOMEAWAY_FEWO = new PointOfSaleId("HOMEAWAY_FEWO", 101, 9003020);
    public static final PointOfSaleId HOMEAWAY_AU = new PointOfSaleId("HOMEAWAY_AU", 102, 9005024);
    public static final PointOfSaleId HOMEAWAY_NZ = new PointOfSaleId("HOMEAWAY_NZ", 103, 9006029);
    public static final PointOfSaleId HOMEAWAY_MX = new PointOfSaleId("HOMEAWAY_MX", 104, 9025005);
    public static final PointOfSaleId HOMEAWAY_CA = new PointOfSaleId("HOMEAWAY_CA", 105, 9002003);
    public static final PointOfSaleId HOMEAWAY_CAFR = new PointOfSaleId("HOMEAWAY_CAFR", 106, 9002004);
    public static final PointOfSaleId HOMEAWAY_SE = new PointOfSaleId("HOMEAWAY_SE", 107, 9023027);
    public static final PointOfSaleId HOMEAWAY_DK = new PointOfSaleId("HOMEAWAY_DK", 108, 9022026);
    public static final PointOfSaleId HOMEAWAY_NO = new PointOfSaleId("HOMEAWAY_NO", 109, 9021025);
    public static final PointOfSaleId HOMEAWAY_IT = new PointOfSaleId("HOMEAWAY_IT", 110, 9003011);
    public static final PointOfSaleId HOMEAWAY_ES = new PointOfSaleId("HOMEAWAY_ES", OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED, 9003009);
    public static final PointOfSaleId HOMEAWAY_PT = new PointOfSaleId("HOMEAWAY_PT", 112, 9003015);
    public static final PointOfSaleId HOMEAWAY_BR = new PointOfSaleId("HOMEAWAY_BR", 113, 9007028);
    public static final PointOfSaleId HOMEAWAY_SG = new PointOfSaleId("HOMEAWAY_SG", 114, 9008031);
    public static final PointOfSaleId HOMEAWAY_JP = new PointOfSaleId("HOMEAWAY_JP", 115, 9009032);
    public static final PointOfSaleId HOMEAWAY_FI = new PointOfSaleId("HOMEAWAY_FI", 116, 9003017);
    public static final PointOfSaleId HOMEAWAY_AT = new PointOfSaleId("HOMEAWAY_AT", 117, 9003008);
    public static final PointOfSaleId HOMEAWAY_UK = new PointOfSaleId("HOMEAWAY_UK", 118, 9004006);
    public static final PointOfSaleId HOMEAWAY_NL = new PointOfSaleId("HOMEAWAY_NL", 119, 9003016);
    public static final PointOfSaleId HOMEAWAY_ABRITEL = new PointOfSaleId("HOMEAWAY_ABRITEL", Constants.SWIPE_MIN_DISTANCE, 9003013);
    public static final PointOfSaleId HOMEAWAY_GR = new PointOfSaleId("HOMEAWAY_GR", 121, 9003019);

    /* compiled from: PointOfSaleId.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u0006H\u0007R.\u0010\u0004\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005j\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/platformfeatures/pos/PointOfSaleId$Companion;", "", "<init>", "()V", "sIdToPOS", "Ljava/util/HashMap;", "", "Lcom/expedia/bookings/platformfeatures/pos/PointOfSaleId;", "Lkotlin/collections/HashMap;", "getPointOfSaleFromId", "id", "PlatformFeatures_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final PointOfSaleId getPointOfSaleFromId(int id4) {
            if (PointOfSaleId.sIdToPOS == null) {
                PointOfSaleId.sIdToPOS = new HashMap();
                for (PointOfSaleId pointOfSaleId : PointOfSaleId.values()) {
                    HashMap map = PointOfSaleId.sIdToPOS;
                    if (map != null) {
                    }
                }
            }
            HashMap map2 = PointOfSaleId.sIdToPOS;
            if (map2 != null) {
                return (PointOfSaleId) map2.get(Integer.valueOf(id4));
            }
            return null;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ PointOfSaleId[] $values() {
        return new PointOfSaleId[]{UNKNOWN, ARGENTINA, AUSTRIA, AUSTRALIA, BELGIUM, BRAZIL, CANADA, GERMANY, DENMARK, SPAIN, FRANCE, HONG_KONG, INDONESIA, IRELAND, INDIA, ITALY, JAPAN, SOUTH_KOREA, MEXICO, MALAYSIA, NETHERLANDS, NORWAY, NEW_ZEALND, PHILIPPINES, SWEDEN, SINGAPORE, THAILAND, TAIWAN, UNITED_KINGDOM, UNITED_STATES, VIETNAM, SWITZERLAND, FINLAND, UNITED_ARAB_EMIRATES, SAUDI_ARABIA, TRAVELOCITY, TRAVELOCITY_CA, WOTIF, WOTIF_NZ, LASTMINUTE, LASTMINUTE_NZ, ORBITZ, CHEAPTICKETS, EBOOKERS_UNITED_KINGDOM, EBOOKERS_SWITZERLAND, EBOOKERS_FINLAND, EBOOKERS_GERMANY, EBOOKERS_IRELAND, EBOOKERS_FRANCE, MRJET_SWEDEN, CARRENTALS_US, HCOM_UNITED_STATES, HCOM_BRAZIL, HCOM_AUSTRALIA, HCOM_GERMANY, HCOM_DENMARK, HCOM_SPAIN, HCOM_FINLAND, HCOM_FRANCE, HCOM_INDONESIA, HCOM_IRELAND, HCOM_ITALY, HCOM_NETHERLANDS, HCOM_PERU, HCOM_PHILIPPINES, HCOM_SWEDEN, HCOM_SINGAPORE, HCOM_UNITED_KINGDOM, HCOM_REST_OF_EUROPE, HCOM_AUSTRIA, HCOM_CANADA, HCOM_MEXICO, HCOM_ARGENTINA, HCOM_SWITZERLAND, HCOM_COLOMBIA, HCOM_HONG_KONG, HCOM_INDIA, HCOM_JAPAN, HCOM_NEW_ZEALAND, HCOM_BELGIUM, HCOM_CHINA, HCOM_NORWAY, HCOM_CHILE, HCOM_THAILAND, HCOM_MALAYSIA, HCOM_SOUTH_KOREA, HCOM_VIETNAM, HCOM_TAIWAN, HCOM_HUNGARY, HCOM_PORTUGAL, HCOM_GREECE, HCOM_TURKEY, HCOM_ICELAND, HCOM_SOUTH_AFRICA, HCOM_LATAM, HCOM_REST_OF_ASIA, HCOM_MIDDLE_EAST_AND_AFRICA, HCOM_UNITED_ARAB_EMIRATES, VRBO_UNITED_STATES, HOMEAWAY_BOOKABACH, HOMEAWAY_STAYZ, HOMEAWAY_FEWO, HOMEAWAY_AU, HOMEAWAY_NZ, HOMEAWAY_MX, HOMEAWAY_CA, HOMEAWAY_CAFR, HOMEAWAY_SE, HOMEAWAY_DK, HOMEAWAY_NO, HOMEAWAY_IT, HOMEAWAY_ES, HOMEAWAY_PT, HOMEAWAY_BR, HOMEAWAY_SG, HOMEAWAY_JP, HOMEAWAY_FI, HOMEAWAY_AT, HOMEAWAY_UK, HOMEAWAY_NL, HOMEAWAY_ABRITEL, HOMEAWAY_GR};
    }

    static {
        PointOfSaleId[] pointOfSaleIdArr$values = $values();
        $VALUES = pointOfSaleIdArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(pointOfSaleIdArr$values);
        INSTANCE = new Companion(null);
    }

    private PointOfSaleId(String str, int i14, int i15) {
        this.id = i15;
    }

    @NotNull
    public static EnumEntries<PointOfSaleId> getEntries() {
        return $ENTRIES;
    }

    @JvmStatic
    public static final PointOfSaleId getPointOfSaleFromId(int i14) {
        return INSTANCE.getPointOfSaleFromId(i14);
    }

    public static PointOfSaleId valueOf(String str) {
        return (PointOfSaleId) Enum.valueOf(PointOfSaleId.class, str);
    }

    public static PointOfSaleId[] values() {
        return (PointOfSaleId[]) $VALUES.clone();
    }

    public final int getId() {
        return this.id;
    }
}
