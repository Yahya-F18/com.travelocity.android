package p597s6;

import androidx.media3.common.C4165a;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.C4203p;
import androidx.media3.common.util.C4212y;
import androidx.media3.container.MdtaMetadataEntry;
import androidx.media3.extractor.metadata.id3.ApicFrame;
import androidx.media3.extractor.metadata.id3.CommentFrame;
import androidx.media3.extractor.metadata.id3.Id3Frame;
import androidx.media3.extractor.metadata.id3.InternalFrame;
import androidx.media3.extractor.metadata.id3.TextInformationFrame;
import com.expedia.bookings.data.SuggestionResultType;
import io.ably.lib.util.AgentHeaderCreator;
import nm3.AbstractC55507l0;
import p037b6.C6064c0;

/* compiled from: MetadataUtil.java */
/* renamed from: s6.h */
/* loaded from: classes12.dex */
public final class C67938h {

    /* renamed from: a */
    public static final String[] f271659a = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Afro-Punk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop", "Abstract", "Art Rock", "Baroque", "Bhangra", "Big beat", "Breakbeat", "Chillout", "Downtempo", "Dub", "EBM", "Eclectic", "Electro", "Electroclash", "Emo", "Experimental", "Garage", "Global", "IDM", "Illbient", "Industro-Goth", "Jam Band", "Krautrock", "Leftfield", "Lounge", "Math Rock", "New Romantic", "Nu-Breakz", "Post-Punk", "Post-Rock", "Psytrance", "Shoegaze", "Space Rock", "Trop Rock", "World Music", "Neoclassical", "Audiobook", "Audio theatre", "Neue Deutsche Welle", "Podcast", "Indie-Rock", "G-Funk", "Dubstep", "Garage Rock", "Psybient"};

    /* renamed from: a */
    public static CommentFrame m213310a(int i14, C4212y c4212y) {
        int iM19420q = c4212y.m19420q();
        if (c4212y.m19420q() == 1684108385) {
            c4212y.m19402V(8);
            String strM19383C = c4212y.m19383C(iM19420q - 16);
            return new CommentFrame("und", strM19383C, strM19383C);
        }
        C4203p.m19342h("MetadataUtil", "Failed to parse comment attribute: " + AbstractC67931a.m213208a(i14));
        return null;
    }

    /* renamed from: b */
    public static ApicFrame m213311b(C4212y c4212y) {
        int iM19420q = c4212y.m19420q();
        if (c4212y.m19420q() != 1684108385) {
            C4203p.m19342h("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int iM213209b = AbstractC67931a.m213209b(c4212y.m19420q());
        String str = iM213209b == 13 ? "image/jpeg" : iM213209b == 14 ? "image/png" : null;
        if (str == null) {
            C4203p.m19342h("MetadataUtil", "Unrecognized cover art flags: " + iM213209b);
            return null;
        }
        c4212y.m19402V(4);
        int i14 = iM19420q - 16;
        byte[] bArr = new byte[i14];
        c4212y.m19415l(bArr, 0, i14);
        return new ApicFrame(str, null, 3, bArr);
    }

    /* renamed from: c */
    public static Metadata.Entry m213312c(C4212y c4212y) {
        int iM19409f = c4212y.m19409f() + c4212y.m19420q();
        int iM19420q = c4212y.m19420q();
        int i14 = (iM19420q >> 24) & SuggestionResultType.REGION;
        try {
            if (i14 == 169 || i14 == 253) {
                int i15 = 16777215 & iM19420q;
                if (i15 == 6516084) {
                    return m213310a(iM19420q, c4212y);
                }
                if (i15 == 7233901 || i15 == 7631467) {
                    return m213317h(iM19420q, "TIT2", c4212y);
                }
                if (i15 == 6516589 || i15 == 7828084) {
                    return m213317h(iM19420q, "TCOM", c4212y);
                }
                if (i15 == 6578553) {
                    return m213317h(iM19420q, "TDRC", c4212y);
                }
                if (i15 == 4280916) {
                    return m213317h(iM19420q, "TPE1", c4212y);
                }
                if (i15 == 7630703) {
                    return m213317h(iM19420q, "TSSE", c4212y);
                }
                if (i15 == 6384738) {
                    return m213317h(iM19420q, "TALB", c4212y);
                }
                if (i15 == 7108978) {
                    return m213317h(iM19420q, "USLT", c4212y);
                }
                if (i15 == 6776174) {
                    return m213317h(iM19420q, "TCON", c4212y);
                }
                if (i15 == 6779504) {
                    return m213317h(iM19420q, "TIT1", c4212y);
                }
            } else {
                if (iM19420q == 1735291493) {
                    return m213316g(c4212y);
                }
                if (iM19420q == 1684632427) {
                    return m213313d(iM19420q, "TPOS", c4212y);
                }
                if (iM19420q == 1953655662) {
                    return m213313d(iM19420q, "TRCK", c4212y);
                }
                if (iM19420q == 1953329263) {
                    return m213318i(iM19420q, "TBPM", c4212y, true, false);
                }
                if (iM19420q == 1668311404) {
                    return m213318i(iM19420q, "TCMP", c4212y, true, true);
                }
                if (iM19420q == 1668249202) {
                    return m213311b(c4212y);
                }
                if (iM19420q == 1631670868) {
                    return m213317h(iM19420q, "TPE2", c4212y);
                }
                if (iM19420q == 1936682605) {
                    return m213317h(iM19420q, "TSOT", c4212y);
                }
                if (iM19420q == 1936679276) {
                    return m213317h(iM19420q, "TSO2", c4212y);
                }
                if (iM19420q == 1936679282) {
                    return m213317h(iM19420q, "TSOA", c4212y);
                }
                if (iM19420q == 1936679265) {
                    return m213317h(iM19420q, "TSOP", c4212y);
                }
                if (iM19420q == 1936679791) {
                    return m213317h(iM19420q, "TSOC", c4212y);
                }
                if (iM19420q == 1920233063) {
                    return m213318i(iM19420q, "ITUNESADVISORY", c4212y, false, false);
                }
                if (iM19420q == 1885823344) {
                    return m213318i(iM19420q, "ITUNESGAPLESS", c4212y, false, true);
                }
                if (iM19420q == 1936683886) {
                    return m213317h(iM19420q, "TVSHOWSORT", c4212y);
                }
                if (iM19420q == 1953919848) {
                    return m213317h(iM19420q, "TVSHOW", c4212y);
                }
                if (iM19420q == 757935405) {
                    return m213314e(c4212y, iM19409f);
                }
            }
            C4203p.m19336b("MetadataUtil", "Skipped unknown metadata entry: " + AbstractC67931a.m213208a(iM19420q));
            c4212y.m19401U(iM19409f);
            return null;
        } finally {
            c4212y.m19401U(iM19409f);
        }
    }

    /* renamed from: d */
    public static TextInformationFrame m213313d(int i14, String str, C4212y c4212y) {
        int iM19420q = c4212y.m19420q();
        if (c4212y.m19420q() == 1684108385 && iM19420q >= 22) {
            c4212y.m19402V(10);
            int iM19394N = c4212y.m19394N();
            if (iM19394N > 0) {
                String str2 = "" + iM19394N;
                int iM19394N2 = c4212y.m19394N();
                if (iM19394N2 > 0) {
                    str2 = str2 + AgentHeaderCreator.AGENT_DIVIDER + iM19394N2;
                }
                return new TextInformationFrame(str, null, AbstractC55507l0.m172889B(str2));
            }
        }
        C4203p.m19342h("MetadataUtil", "Failed to parse index/count attribute: " + AbstractC67931a.m213208a(i14));
        return null;
    }

    /* renamed from: e */
    public static Id3Frame m213314e(C4212y c4212y, int i14) {
        String strM19383C = null;
        String strM19383C2 = null;
        int i15 = -1;
        int i16 = -1;
        while (c4212y.m19409f() < i14) {
            int iM19409f = c4212y.m19409f();
            int iM19420q = c4212y.m19420q();
            int iM19420q2 = c4212y.m19420q();
            c4212y.m19402V(4);
            if (iM19420q2 == 1835360622) {
                strM19383C = c4212y.m19383C(iM19420q - 12);
            } else if (iM19420q2 == 1851878757) {
                strM19383C2 = c4212y.m19383C(iM19420q - 12);
            } else {
                if (iM19420q2 == 1684108385) {
                    i15 = iM19409f;
                    i16 = iM19420q;
                }
                c4212y.m19402V(iM19420q - 12);
            }
        }
        if (strM19383C == null || strM19383C2 == null || i15 == -1) {
            return null;
        }
        c4212y.m19401U(i15);
        c4212y.m19402V(16);
        return new InternalFrame(strM19383C, strM19383C2, c4212y.m19383C(i16 - 16));
    }

    /* renamed from: f */
    public static MdtaMetadataEntry m213315f(C4212y c4212y, int i14, String str) {
        while (true) {
            int iM19409f = c4212y.m19409f();
            if (iM19409f >= i14) {
                return null;
            }
            int iM19420q = c4212y.m19420q();
            if (c4212y.m19420q() == 1684108385) {
                int iM19420q2 = c4212y.m19420q();
                int iM19420q3 = c4212y.m19420q();
                int i15 = iM19420q - 16;
                byte[] bArr = new byte[i15];
                c4212y.m19415l(bArr, 0, i15);
                return new MdtaMetadataEntry(str, bArr, iM19420q3, iM19420q2);
            }
            c4212y.m19401U(iM19409f + iM19420q);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0011  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static androidx.media3.extractor.metadata.id3.TextInformationFrame m213316g(androidx.media3.common.util.C4212y r3) {
        /*
            int r3 = m213319j(r3)
            r0 = 0
            if (r3 <= 0) goto L11
            java.lang.String[] r1 = p597s6.C67938h.f271659a
            int r2 = r1.length
            if (r3 > r2) goto L11
            int r3 = r3 + (-1)
            r3 = r1[r3]
            goto L12
        L11:
            r3 = r0
        L12:
            if (r3 == 0) goto L20
            androidx.media3.extractor.metadata.id3.TextInformationFrame r1 = new androidx.media3.extractor.metadata.id3.TextInformationFrame
            java.lang.String r2 = "TCON"
            nm3.l0 r3 = nm3.AbstractC55507l0.m172889B(r3)
            r1.<init>(r2, r0, r3)
            return r1
        L20:
            java.lang.String r3 = "MetadataUtil"
            java.lang.String r1 = "Failed to parse standard genre code"
            androidx.media3.common.util.C4203p.m19342h(r3, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p597s6.C67938h.m213316g(androidx.media3.common.util.y):androidx.media3.extractor.metadata.id3.TextInformationFrame");
    }

    /* renamed from: h */
    public static TextInformationFrame m213317h(int i14, String str, C4212y c4212y) {
        int iM19420q = c4212y.m19420q();
        if (c4212y.m19420q() == 1684108385) {
            c4212y.m19402V(8);
            return new TextInformationFrame(str, null, AbstractC55507l0.m172889B(c4212y.m19383C(iM19420q - 16)));
        }
        C4203p.m19342h("MetadataUtil", "Failed to parse text attribute: " + AbstractC67931a.m213208a(i14));
        return null;
    }

    /* renamed from: i */
    public static Id3Frame m213318i(int i14, String str, C4212y c4212y, boolean z14, boolean z15) {
        int iM213319j = m213319j(c4212y);
        if (z15) {
            iM213319j = Math.min(1, iM213319j);
        }
        if (iM213319j >= 0) {
            return z14 ? new TextInformationFrame(str, null, AbstractC55507l0.m172889B(Integer.toString(iM213319j))) : new CommentFrame("und", str, Integer.toString(iM213319j));
        }
        C4203p.m19342h("MetadataUtil", "Failed to parse uint8 attribute: " + AbstractC67931a.m213208a(i14));
        return null;
    }

    /* renamed from: j */
    public static int m213319j(C4212y c4212y) {
        c4212y.m19402V(4);
        if (c4212y.m19420q() == 1684108385) {
            c4212y.m19402V(8);
            return c4212y.m19388H();
        }
        C4203p.m19342h("MetadataUtil", "Failed to parse uint8 attribute value");
        return -1;
    }

    /* renamed from: k */
    public static void m213320k(int i14, C6064c0 c6064c0, C4165a.b bVar) {
        if (i14 == 1 && c6064c0.m26908a()) {
            bVar.m18914R(c6064c0.f31735a).m18915S(c6064c0.f31736b);
        }
    }

    /* renamed from: l */
    public static void m213321l(int i14, Metadata metadata, C4165a.b bVar, Metadata... metadataArr) {
        Metadata metadata2 = new Metadata(new Metadata.Entry[0]);
        if (metadata != null) {
            for (int i15 = 0; i15 < metadata.m18845e(); i15++) {
                Metadata.Entry entryM18844d = metadata.m18844d(i15);
                if (entryM18844d instanceof MdtaMetadataEntry) {
                    MdtaMetadataEntry mdtaMetadataEntry = (MdtaMetadataEntry) entryM18844d;
                    if (!mdtaMetadataEntry.f23078d.equals("com.android.capture.fps")) {
                        metadata2 = metadata2.m18841a(mdtaMetadataEntry);
                    } else if (i14 == 2) {
                        metadata2 = metadata2.m18841a(mdtaMetadataEntry);
                    }
                }
            }
        }
        for (Metadata metadata3 : metadataArr) {
            metadata2 = metadata2.m18842b(metadata3);
        }
        if (metadata2.m18845e() > 0) {
            bVar.m18924b0(metadata2);
        }
    }
}
