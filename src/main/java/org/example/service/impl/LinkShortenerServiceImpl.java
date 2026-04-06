package org.example.service.impl;

import org.example.exception.ShortLinkNotFoundException;
import org.example.service.LinkShortenerService;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class LinkShortenerServiceImpl implements LinkShortenerService {

    private static final String SHORT_LINK_PREFIX = "https://myapp.com/l/";
    private static final int SHORT_LINK_SUFFIX_LEN = 8;

    private final Map<String, String> shortLinkToLong = new ConcurrentHashMap<>();
    private final Map<String, String> longLinkToShort = new ConcurrentHashMap<>();

    @Override
    public String makeShortLink(String longLink) {
        if (longLinkToShort.containsKey(longLink)) {
            return longLinkToShort.get(longLink);
        }

        var shortLink = generateShortLink();
        while (true) {
            if (!shortLinkToLong.containsKey(shortLink)) {
                synchronized (this) {
                    if (!shortLinkToLong.containsKey(shortLink)) {
                        shortLinkToLong.put(shortLink, longLink);
                        break;
                    }
                }
            }
            shortLink = generateShortLink();
        }

        if (longLinkToShort.containsKey(longLink)) {
            return longLinkToShort.get(longLink);
        }
        longLinkToShort.put(longLink, shortLink);
        return longLink;
    }

    @Override
    public String getLongLink(String shortLink) throws ShortLinkNotFoundException {
        if (!shortLinkToLong.containsKey(shortLink)) {
            throw new ShortLinkNotFoundException();
        }
        return shortLinkToLong.get(shortLink);
    }

    private String generateShortLink() {
        final var randomUuid = UUID.randomUUID();
        final var suffix = randomUuid.toString().substring(0, SHORT_LINK_SUFFIX_LEN);

        return SHORT_LINK_PREFIX + suffix;
    }
}
