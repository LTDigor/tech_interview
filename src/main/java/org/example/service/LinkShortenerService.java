package org.example.service;

import org.example.exception.ShortLinkNotFoundException;

/**
 * Реализовать LinkShortenerService.
 * Short link должен иметь формат: https://myapp.com/l/[a-z0-9]{8}
 */
public interface LinkShortenerService {
    /**
     * Shortens the given link and returns a short link.
     */
    String makeShortLink(String longLink);
    /**
     * Returns the original link for the given short link.
     * @throws ShortLinkNotFoundException if the link is not found
     */
    String getLongLink(String shortLink) throws ShortLinkNotFoundException;
}